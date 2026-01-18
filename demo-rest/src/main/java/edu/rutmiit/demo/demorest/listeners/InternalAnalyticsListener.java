package edu.rutmiit.demo.demorest.listeners;

import edu.rutmiit.demo.events.GameRatedEvent;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class InternalAnalyticsListener {

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "q.demorest.analytics.log", durable = "true"),
                    exchange = @Exchange(name = "analytics-fanout", type = "fanout")
            )
    )
    public void logRating(GameRatedEvent event) {
        System.out.println("We just rated game \"" + event.title() + "\" (ID: " + event.gameId() + ") with score: " + event.score());
    }
}

