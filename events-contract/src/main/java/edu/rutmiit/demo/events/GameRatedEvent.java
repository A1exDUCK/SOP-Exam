package edu.rutmiit.demo.events;

import java.io.Serializable;

public record GameRatedEvent(
        Long gameId,
        String title,
        Double score,
        String verdict
) implements Serializable {}
