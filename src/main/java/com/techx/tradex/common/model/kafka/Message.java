package com.techx.tradex.common.model.kafka;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;

import java.io.IOException;
import java.util.UUID;

@Data
public class Message {
    private MessageTypeEnum messageType;
    private String sourceId;
    private String transactionId;
    private String messageId;
    private String uri;
    private ResponseDestination responseDestination;
    private Object data;

    public <T> T getData(ObjectMapper objectMapper, Class<T> clazz) throws IOException {
        return objectMapper.readValue(objectMapper.writeValueAsBytes(data), clazz);
    }

    public <T> T getData(ObjectMapper objectMapper, TypeReference<T> typeReference) throws IOException {
        return objectMapper.readValue(objectMapper.writeValueAsBytes(data), typeReference);
    }

    public static Message create(String uri, String sourceId, Object data) {
        Message message = new Message();
        message.setMessageType(MessageTypeEnum.MESSAGE);
        message.setSourceId(sourceId);
        message.setMessageId(UUID.randomUUID().toString());
        message.setUri(uri);
        message.setResponseDestination(null);
        message.setData(data);

        return message;
    }

    @JsonIgnore
    public String getPartitionKey() {
        if (this.data instanceof Body) {
            return ((Body) this.data).getPartitionKey();
        }
        return null;
    }

    @JsonIgnore
    public String getMessageKey() {
        if (this.data instanceof Body) {
            return ((Body) this.data).getMessageKey();
        }
        return null;
    }
}
