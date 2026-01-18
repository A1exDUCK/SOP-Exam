package edu.rutmiit.demo.events;

import java.io.Serializable;

public record GameCreatedEvent(
        Long gameId,
        String title,
        String publisherName
) implements Serializable {}
