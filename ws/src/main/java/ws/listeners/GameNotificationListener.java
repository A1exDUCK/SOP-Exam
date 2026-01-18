package ws.listeners;

import edu.rutmiit.demo.events.GameCreatedEvent;
import edu.rutmiit.demo.events.GameRatedEvent;
import io.micrometer.observation.annotation.Observed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import ws.handler.NotificationWebSocketHandler;

@Component
public class GameNotificationListener {

    private static final Logger log = LoggerFactory.getLogger(GameNotificationListener.class);
    private final NotificationWebSocketHandler webSocketHandler;

    public GameNotificationListener(NotificationWebSocketHandler webSocketHandler) {
        this.webSocketHandler = webSocketHandler;
    }

    @Observed(name = "rabbitmq.listener", contextualName = "handle-game-created")
    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "q.notification.websocket", durable = "true"),
                    exchange = @Exchange(name = "games-exchange", type = "topic"),
                    key = "game.created"
            )
    )
    public void handleGameCreatedEvent(GameCreatedEvent event) {
        log.info("Received game created event: gameId={}, title={}, publisher={}", 
                event.gameId(), event.title(), event.publisherName());
        
        String message = String.format("🎮 Новая игра добавлена: %s (ID: %d, Издатель: %s)", 
                event.title(), event.gameId(), event.publisherName());
        int sent = webSocketHandler.broadcast(message);
        log.info("Sent notification to {} WebSocket clients", sent);
    }

    @Observed(name = "rabbitmq.listener", contextualName = "handle-game-rated")
    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "q.notification.ratings", durable = "true"),
                    exchange = @Exchange(name = "analytics-fanout", type = "fanout")
            )
    )
    public void handleGameRatedEvent(GameRatedEvent event) {
        log.info("Received game rated event: gameId={}, title={}, score={}, verdict={}", 
                event.gameId(), event.title(), event.score(), event.verdict());
        
        String emoji;
        switch (event.verdict()) {
            case "Изумительно":
                emoji = "🌟";
                break;
            case "Похвально":
                emoji = "⭐";
                break;
            case "Проходняк":
                emoji = "😐";
                break;
            case "Мусор":
                emoji = "📉";
                break;
            default:
                emoji = "🎮";
        }
        
        String message = String.format("%s Игра \"%s\" получила рейтинг: %.1f/10.0 (%s)", 
                emoji, event.title(), event.score(), event.verdict());
        int sent = webSocketHandler.broadcast(message);
        log.info("Sent rating notification to {} WebSocket clients", sent);
    }
}

