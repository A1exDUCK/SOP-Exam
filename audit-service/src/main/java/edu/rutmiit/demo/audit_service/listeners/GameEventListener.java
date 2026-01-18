package edu.rutmiit.demo.audit_service.listeners;

import edu.rutmiit.demo.events.GameCreatedEvent;
import edu.rutmiit.demo.events.GameRatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class GameEventListener {

    private static final Logger log = LoggerFactory.getLogger(GameEventListener.class);

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "notification-queue", durable = "true"),
            exchange = @Exchange(name = "games-exchange", type = "topic"),
            key = "game.created"
    ))
    public void handleGameCreatedEvent(GameCreatedEvent event) {
        log.info("Received new game event: gameId={}, title={}, publisher={}.", event.gameId(), event.title(), event.publisherName());
    }

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "q.audit.analytics", durable = "true"),
                    exchange = @Exchange(name = "analytics-fanout", type = "fanout")
            )
    )
    public void handleRating(GameRatedEvent event) {
        log.info("NOTIFY: Sending email. Game \"{}\" (ID: {}) has new rating: {}", event.title(), event.gameId(), event.score());
    }

}
