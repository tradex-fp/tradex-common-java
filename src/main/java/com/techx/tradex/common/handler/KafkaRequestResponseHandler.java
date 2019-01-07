package com.techx.tradex.common.handler;

import com.techx.tradex.common.model.kafka.Message;
import com.techx.tradex.common.model.kafka.MessageTypeEnum;
import com.techx.tradex.common.utils.LambdaExceptionUtil.Consumer_WithExceptions;
import com.techx.tradex.common.utils.Pair;
import com.techx.tradex.common.utils.Wrapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import rx.Observable;
import rx.subjects.AsyncSubject;
import rx.subjects.Subject;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

public class KafkaRequestResponseHandler extends KafkaSendOutHandler {
    private static final Logger log = LoggerFactory.getLogger(KafkaRequestResponseHandler.class);
    protected String responseTopic;
    protected ConcurrentHashMap<String, Subject<Message, Message>> pendingSyncRequests = new ConcurrentHashMap<>();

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

    public Observable<Message> sendRequest(String topic, String uri, String srcId, Object content) throws IOException {
        AsyncSubject subject = AsyncSubject.create();
        Message message = createMessage(MessageTypeEnum.REQUEST, uri, responseTopic, srcId, content);
        pendingRequests.put(message.getMessageId(), subject);
        sendOut.accept(new Pair<>(this.getTopic(topic), message));
        return subject;
    }

    public Message sendSyncRequest(String topic, String uri, String srcId, Object content) throws IOException, InterruptedException {
        Wrapper<Message> result = Wrapper.create(null);
        AsyncSubject<Message> subject = AsyncSubject.create();
        subject.subscribe((Message response) -> {
            result.setV(response);
            subject.notify();
        });
        Message message = createMessage(MessageTypeEnum.REQUEST, uri, responseTopic, srcId, content);
        pendingSyncRequests.put(message.getMessageId(), subject);
        sendOut.accept(new Pair<>(this.getTopic(topic), message));
        subject.wait();
        return result.getV();
    }

    public Observable<Message> sendRequest(String topic, String uri, Object content) throws IOException {
        return this.sendRequest(topic, uri, this.sourceId, content);
    }

    public void sendRequestNoResponse(String topic, String uri, Object content) throws IOException {
        this.sendRequestNoResponse(topic, uri, this.sourceId, content);
    }

    public void sendRequestNoResponse(String topic, String uri, String sourceId, Object content) throws IOException {
        Message message = createMessage(MessageTypeEnum.REQUEST, uri, responseTopic, uri, sourceId, content, false);
        sendOut.accept(new Pair<>(this.getTopic(topic), message));
    }

    public void sendRequestNoResponseSafe(String topic, String uri, Object content) {
        try {
            this.sendRequestNoResponse(topic, uri, content);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
        }
    }

    public Message sendMessageSafe(String topic, String uri, Object content) {
        return this.sendMessageSafe(topic, uri, content, this.responseTopic);
    }

    public Message sendMessage(String topic, String uri, Object content) throws IOException {
        return this.sendMessage(topic, uri, content, this.responseTopic);
    }

    public Message sendMessage(String topic, String uri, String sourceId, Object content) throws IOException {
        return this.sendMessage(topic, uri, sourceId, content, this.responseTopic);
    }

    public Observable sendRequestSafe(String topic, String uri, Object content) {
        try {
            return this.sendRequest(topic, uri, content);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }


    protected void extendedProcess(Message message) {
        // for derived class
    }

    public void processMessage(Message message) {
        if (message.getMessageType() == MessageTypeEnum.RESPONSE) {
            if (this.pendingRequests.containsKey(message.getMessageId())) {
                response(message, this.pendingRequests);
            } else if (this.pendingSyncRequests.containsKey(message.getMessageId())) {
                response(message, this.pendingSyncRequests);
            }
        }
    }

    private void response(Message message, ConcurrentHashMap<String, Subject<Message, Message>> pendingRequests) {
        Subject<Message, Message> subject = pendingRequests.get(message.getMessageId());
        subject.onNext(message);
        subject.onCompleted();
    }

}
