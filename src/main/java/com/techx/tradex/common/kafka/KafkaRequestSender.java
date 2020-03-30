package com.techx.tradex.common.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.techx.tradex.common.handler.KafkaRequestResponseHandler;
import com.techx.tradex.common.model.kafka.Message;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.Properties;

public class KafkaRequestSender extends KafkaRequestResponseHandler {
    private static final Logger log = LoggerFactory.getLogger(KafkaRequestSender.class);

    private KafkaProducer<String, String> producer;
    private KafkaConsumer<String, String> consumer;

    public KafkaRequestSender(ObjectMapper om, String kafkaServers, String clusterId, String nodeId) {
        super();
        this.init(om, kafkaServers, clusterId, nodeId, false);
    }

    public KafkaRequestSender(ObjectMapper om, String kafkaServers, String clusterId, String nodeId, boolean enableIdempotence) {
        super();
        this.init(om, kafkaServers, clusterId, nodeId, enableIdempotence);
    }

    private void init(ObjectMapper om, String kafkaServers, String clusterId, String nodeId, boolean enableIdempotence) {
        this.producer = new KafkaProducer<>(kafkaServers, null, new Properties(), enableIdempotence);
        this.responseTopic = clusterId + "." + nodeId;
        this.sendOut = pair -> {
            Message msg = pair.getRight();
            String msgKey = msg.getMessageKey();
            if (msgKey == null) {
                msgKey = this.getMessageKey() + "";
            }
            String msgString = om.writeValueAsString(msg);
            if (msg.isLog()) {
                log.warn("send {} with data '{}'", pair.getLeft(), msgString);
            }
            this.producer.send(new ProducerRecord<>(pair.getLeft(), msgKey, msgString));
        };
        ConsumerHandler<String, String> handler = record -> {
            log.info("receive response: {}", record);
            Message msg;
            try {
                msg = om.readValue(record.value(), Message.class);
            } catch (Exception e) {
                log.error("fail to parse response: {}", record.value());
                return;
            }
            try {
                KafkaRequestSender.super.processMessage(msg);
            } catch (Exception e) {
                log.error("fail to handle response: {}", msg);
            }
        };
        this.consumer = new KafkaConsumer<>(kafkaServers, this.responseTopic, Arrays.asList(this.responseTopic), new Properties(), handler);
        new Thread(this.consumer).start();
    }

    public void stop() {
        this.consumer.stop();
    }
}
