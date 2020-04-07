package com.techx.tradex.common.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.techx.tradex.common.handler.BaseRequestHandler;
import com.techx.tradex.common.model.kafka.Message;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;
import java.util.Properties;

public abstract class KafkaRequestHandler extends BaseRequestHandler {
    private static final Logger log = LoggerFactory.getLogger(KafkaRequestHandler.class);

    private KafkaProducer<String, String> producer;
    private ThreadedKafkaConsumer<String, String> consumer;

    public KafkaRequestHandler(ObjectMapper om, String bootStrapServer, String clusterId, int maxThread) {
        super(null, null);
        this.init(om, bootStrapServer, clusterId, null, maxThread, null);
    }

    public KafkaRequestHandler(ObjectMapper om, String bootStrapServer, String clusterId, List<String> topics, int maxThread, KafkaProducer<String, String> producer) {
        super(null, null);
        this.init(om, bootStrapServer, clusterId, topics, maxThread, producer);
    }

    private void init(ObjectMapper om, String bootStrapServer, String clusterId, List<String> topics, int maxThread, KafkaProducer<String, String> producer) {
        this.producer = producer == null ? new KafkaProducer<>(bootStrapServer, null, new Properties()) : producer;
        this.sendOut = pair -> {
            Message msg = pair.getRight();
            String messageKey = msg.getMessageKey();
            if (messageKey == null) {
                messageKey = this.getMessageKey() + "";
            }
            this.producer.send(new ProducerRecord<>(pair.getLeft(), messageKey, om.writeValueAsString(pair.getRight())));
        };
        ConsumerHandler<String, String> handler = record -> {
            log.info("receive msg: {} with key {}", record.value(), record.key());
            try {
                Message msg = om.readValue(record.value(), Message.class);
                KafkaRequestHandler.super.process(msg);
            } catch (Exception e) {
                log.error("fail to parse message {}", record, e);
            }
        };
        List<String> consumeTopics = topics == null ? Arrays.asList(clusterId) : topics;
        this.consumer = new ThreadedKafkaConsumer<>(bootStrapServer, clusterId, consumeTopics, new Properties(), handler, maxThread);
    }

    public void stop() {
        this.consumer.stop();
    }
}
