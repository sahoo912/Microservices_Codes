package com.example.streams.service;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Produced;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.support.serializer.JsonSerde;
import org.springframework.stereotype.Service;

import com.example.streams.model.OrderEvents;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class OrderStreamProcessor {

	@Bean
	public KStream<String, OrderEvents> process(StreamsBuilder builder) {

	    KStream<String, OrderEvents> stream =
	            builder.stream("mysql-kafka-stream-topic",
	                    Consumed.with(Serdes.String(),
	                    new JsonSerde<>(OrderEvents.class)));

	    // ✅ Filter
	    KStream<String, OrderEvents> filtered =
	            stream.filter((key, value) -> value.getPrice() > 1000);

	    // ✅ Transform properly
	    KStream<String, OrderEvents> transformed =
	            filtered.mapValues(order -> {
	                order.setName(order.getName().toUpperCase());
	                return order;
	            });

	    // ✅ Send to output topic BEFORE return
	    transformed.to("processed-orders-topic",
	            Produced.with(Serdes.String(),
	            new JsonSerde<>(OrderEvents.class)));

	    // ✅ return at the end only
	    return transformed;
	}
	
}
