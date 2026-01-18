package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.demorest.config.RabbitMQConfig;
import edu.rutmiit.demo.demorest.service.GameService;
import edu.rutmiit.demo.events.GameRatedEvent;
import grpc.demo.AnalyticsServiceGrpc;
import grpc.demo.GameRatingRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "game-ratings", description = "API для оценки игр (рейтинг от 1.0 до 10.0). Вердикты: Мусор (1.0-3.0), Проходняк (3.1-5.0), Похвально (5.1-7.5), Изумительно (7.6-10.0)")
public class RatingController {

    @GrpcClient("analytics-service")
    private AnalyticsServiceGrpc.AnalyticsServiceBlockingStub analyticsStub;

    private final RabbitTemplate rabbitTemplate;
    private final GameService gameService;

    public RatingController(RabbitTemplate rabbitTemplate, GameService gameService) {
        this.rabbitTemplate = rabbitTemplate;
        this.gameService = gameService;
    }

    @Operation(
            summary = "Оценить игру",
            description = "Генерирует рейтинг для игры от 1.0 до 10.0 и отправляет событие в систему аналитики. " +
                    "Вердикт определяется по баллу: Мусор (1.0-3.0), Проходняк (3.1-5.0), Похвально (5.1-7.5), Изумительно (7.6-10.0)"
    )
    @ApiResponse(responseCode = "200", description = "Рейтинг успешно рассчитан")
    @ApiResponse(responseCode = "404", description = "Игра не найдена")
    @PostMapping("/api/games/{id}/rate")
    public String rateGame(
            @Parameter(description = "ID игры для оценки", required = true) @PathVariable Long id
    ) {
        var game = gameService.findGameById(id);
        
        var request = GameRatingRequest.newBuilder().setGameId(id).setCategory("General").build();
        var gRpcResponse = analyticsStub.calculateGameRating(request);

        var event = new GameRatedEvent(gRpcResponse.getGameId(), game.getTitle(), gRpcResponse.getRatingScore(), gRpcResponse.getVerdict());

        rabbitTemplate.convertAndSend(RabbitMQConfig.FANOUT_EXCHANGE, "", event);

        return "Rating calculated for \"" + game.getTitle() + "\": " + gRpcResponse.getRatingScore();
    }
}

