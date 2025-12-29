package com.amyndev.analyticsservice;

import com.amyndev.analyticsservice.model.OrderEvent;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.Grouped;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.function.Function;

@Configuration
public class AnalyticsConfig {

    @Bean
    public Function<KStream<String, OrderEvent>, KStream<String, Double>> analytics() {
        return (input) -> input
                .map((k, v) -> new KeyValue<>("total-orders", v.getPrice() * v.getQuantity()))
                .groupByKey(Grouped.with(Serdes.String(), Serdes.Double()))
                .windowedBy(TimeWindows.of(Duration.ofSeconds(5)))
                .reduce(Double::sum, Materialized.as("total-store"))
                .toStream()
                .map((k, v) -> new KeyValue<>(k.key(), v))
                .peek((k, v) -> System.out.println("Total Orders (last 5s) => " + v));
    }
}
