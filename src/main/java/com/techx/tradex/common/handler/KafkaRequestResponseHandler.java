package com.techx.tradex.common.handler;

import com.techx.tradex.common.model.kafka.Message;
import com.techx.tradex.common.model.kafka.MessageTypeEnum;
import com.techx.tradex.common.model.kafka.ResponseDestination;
import com.techx.tradex.common.utils.LambdaExceptionUtil.Consumer_WithExceptions;
import com.techx.tradex.common.utils.Pair;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import rx.Observable;
import rx.subjects.AsyncSubject;
import rx.subjects.Subject;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class KafkaRequestResponseHandler {
    private static final Logger log = LoggerFactory.getLogger(KafkaRequestResponseHandler.class);
    private static final Integer MAX_MESSAGE_KEY = Integer.MAX_VALUE;

    protected ConcurrentHashMap<String, Subject> pendingRequests = new ConcurrentHashMap<>();
    protected Consumer_WithExceptions<Pair<String, Message>, IOException> sendOut;
    protected String responseTopic;
    protected String commonSendOut;
    @Setter
    protected String sourceId;
    protected AtomicInteger messageKey = new AtomicInteger(0);

    protected int getMessageKey() {
        return this.messageKey.getAndUpdate(current -> current == MAX_MESSAGE_KEY ? 0 : current + 1);
    }

    protected KafkaRequestResponseHandler() {

    }

    public KafkaRequestResponseHandler(
            Consumer_WithExceptions<Pair<String, Message>, IOException> sendOut
            , String responseTopic
            , String commonSendOut
    ) {
        this.sendOut = sendOut;
        this.responseTopic = responseTopic;
        this.commonSendOut = commonSendOut;
    }

    protected void extendedProcess(Message message) {
        // for derived class
    }


    public Observable sendRequestSafe(String topic, String uri, Object content) {
        try {
            return this.sendRequest(topic, uri, content);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }

    public void sendRequestNoResponseSafe(String topic, String uri, Object content) {
        try {
            this.sendRequestNoResponse(topic, uri, content);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
        }
    }

    public Message sendMessageSafe(String topic, String uri, Object content) {
        try {
            return sendMessage(topic, uri, content);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }

    public void processMessage(Message message) {
        if (message.getMessageType() == MessageTypeEnum.RESPONSE
                && this.pendingRequests.containsKey(message.getMessageId())) {
            Subject subject = this.pendingRequests.get(message.getMessageId());
            subject.onNext(message.getData());
            subject.onCompleted();
        }
    }

    public Observable sendRequest(String topic, String uri, Object content) throws IOException {
        return this.sendRequest(topic, uri, this.sourceId, content);
    }

    public Observable sendRequest(String topic, String uri, String srcId, Object content) throws IOException {
        AsyncSubject subject = AsyncSubject.create();
        Message message = createMessage(MessageTypeEnum.REQUEST, uri, responseTopic, srcId, content);
        pendingRequests.put(message.getMessageId(), subject);
        sendOut.accept(new Pair<>(this.getTopic(topic), message));
        return subject;
    }

    public void sendRequestNoResponse(String topic, String uri, Object content) throws IOException {
        this.sendRequestNoResponse(topic, uri, this.sourceId, content);
    }

    public void sendRequestNoResponse(String topic, String uri, String sourceId, Object content) throws IOException {
        Message message = createMessage(MessageTypeEnum.REQUEST, uri, responseTopic, uri, sourceId, content, false);
        sendOut.accept(new Pair<>(this.getTopic(topic), message));
    }

    public Message sendMessage(String topic, String uri, Object content) throws IOException {
        return this.sendMessage(topic, uri, this.sourceId, content);
    }

    public Message sendMessage(String topic, String uri, String sourceId, Object content) throws IOException {
        Message message = createMessage(MessageTypeEnum.MESSAGE, uri, responseTopic, sourceId, content);
        sendOut.accept(new Pair<>(this.getTopic(topic), message));
        return message;
    }

    protected Message createMessage(MessageTypeEnum type, String uri, String responseTopic, String sourceId, Object content) {
        return createMessage(type, uri, responseTopic, uri, sourceId, content, true);
    }

    protected Message createMessage(MessageTypeEnum type, String uri, String responseTopic
            , String responseUri, String sourceId, Object content, boolean requireResponse) {
        Message message = new Message();
        message.setData(content);
        message.setUri(uri);
        message.setMessageType(type);
        message.setSourceId(sourceId);
        if (requireResponse) {
            message.setResponseDestination(new ResponseDestination(responseTopic, responseUri));
        }
        message.setMessageId(UUID.randomUUID().toString());
        return message;
    }

    public String getTopic(String topic) {
        return commonSendOut.replace("{topic}", topic);
    }

    /**
     * see {@link https://www.quora.com/In-Kafka-when-a-producer-publishes-multiple-messages-to-the-same-topic-do-they-go-to-the-same-partitions}
     * <p>
     * Let’s assume you have created a topic with 3 partitions (could be N).
     * First, let me stress that you SHOULDN’T have to specify the partition you send data to, only the topic. All that magic is handled by the Kafka Client for a very good reason. Let’s consider a few use cases.
     * if you publish multiple messages without providing any key, then the messages are randomly assigned to the partitions, therefore they are pretty even.
     * If you publish a key with your message (think for example, user_id if your topic is about users), then the key will be hashed, and the messages that have the same key will always go to the same partition (this really helps for partial ordering)
     * If your key is diverse enough (a lot of values), then again, you end up with even partitions.
     * If your key is not diverse (think only a few values), then you end up with very uneven partitions
     * In the case you really want to have control over where your keys go, you can write our own Partitioner. I don’t recommend this unless you know what you’re doing.
     * </p>
     * <p>
     * if messages have the same message key, then they are forwarded to the same partition
     * and send to node which is connect to the same partition.
     * If messages have the same partition key, then they are forwarded to very specific partition??? not sure
     * . need to research more
     * </p>
     * For now: no need partition key yet.
     * <ul>
     * <li>implement DefaultPartitionKey and override method getMessageKey
     * , if you want to control al message from the same category cme to a processor</li>
     * <li>if you don't this class gonna assign a round robin number for message key</li>
     * </ul>
     *
     * @param partitionKey
     * @param messageKey
     * @param message
     * @return
     */
    public Map<String, Object> getHeader(String partitionKey, String messageKey, Message message) {
        Map<String, Object> header = new HashMap<>();
        String pKey = message.getPartitionKey();
        String mKey = message.getMessageKey();
        if (mKey == null) {
            mKey = String.valueOf(getMessageKey());
        }
        header.put(messageKey, mKey);
        if (pKey != null && !pKey.isEmpty()) {
            header.put(partitionKey, pKey);
        }
        return header;
    }
}
