package com.techx.tradex.common.handler;

import com.techx.tradex.common.model.kafka.Body;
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

public class KafkaRequestResponseHandler {
    private static final Logger log = LoggerFactory.getLogger(KafkaRequestResponseHandler.class);

    protected ConcurrentHashMap<String, Subject> pendingRequests = new ConcurrentHashMap<>();
    protected Consumer_WithExceptions<Pair<String, Message>, IOException> sendOut;
    protected String responseTopic;
    protected String commonSendOut;
    @Setter
    protected String sourceId;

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



    public Observable sendRequestSafe(String topic, String uri, Body content) {
        try {
            return this.sendRequest(topic, uri, content);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }

    public void sendRequestNoResponseSafe(String topic, String uri, Body content) {
        try {
            this.sendRequestNoResponse(topic, uri, content);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
        }
    }

    public Message sendMessageSafe(String topic, String uri, Body content) {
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

    public Observable sendRequest(String topic, String uri, Body content) throws IOException {
        return this.sendRequest(topic, uri, this.sourceId, content);
    }

    public Observable sendRequest(String topic, String uri, String srcId, Body content) throws IOException {
        AsyncSubject subject = AsyncSubject.create();
        Message message = createMessage(MessageTypeEnum.REQUEST, uri, responseTopic, srcId, content);
        pendingRequests.put(message.getMessageId(), subject);
        sendOut.accept(new Pair<>(this.getTopic(topic), message));
        return subject;
    }

    public void sendRequestNoResponse(String topic, String uri, Body content) throws IOException {
        this.sendRequestNoResponse(topic, uri, this.sourceId, content);
    }

    public void sendRequestNoResponse(String topic, String uri, String sourceId, Body content) throws IOException {
        Message message = createMessage(MessageTypeEnum.REQUEST, uri, responseTopic, uri, sourceId, content, false);
        sendOut.accept(new Pair<>(this.getTopic(topic), message));
    }

    public Message sendMessage(String topic, String uri, Body content) throws IOException {
        return this.sendMessage(topic, uri, this.sourceId, content);
    }

    public Message sendMessage(String topic, String uri, String sourceId, Body content) throws IOException {
        Message message = createMessage(MessageTypeEnum.MESSAGE, uri, responseTopic, sourceId, content);
        sendOut.accept(new Pair<>(this.getTopic(topic), message));
        return message;
    }

    protected Message createMessage(MessageTypeEnum type, String uri, String responseTopic, String sourceId, Body content) {
        return createMessage(type, uri, responseTopic, uri, sourceId, content, true);
    }

    protected Message createMessage(MessageTypeEnum type, String uri, String responseTopic
            , String responseUri, String sourceId, Body content, boolean requireResponse) {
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

    public Map<String, Object> getHeader(String partitionKey, String messageKey, Message message) {
        Map<String, Object> header = new HashMap<>();
        String pKey = message.getPartitionKey();
        String mKey = message.getMessageKey();
        if (mKey != null && !mKey.isEmpty()) {
            header.put(messageKey, mKey);
        }
        if (pKey != null && !pKey.isEmpty()) {
            header.put(partitionKey, pKey);
            if (header.size() == 1) {
                header.put(messageKey, pKey);
            }
        }
        return header;
    }
}
