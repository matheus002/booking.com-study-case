package com.devlab.reservationservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "pubsub")
public record PubSubProperties(
        String projectId,
        String emulatorHost,
        Topic topic
) {
    public record Topic(String reservationCreated) {}
}
