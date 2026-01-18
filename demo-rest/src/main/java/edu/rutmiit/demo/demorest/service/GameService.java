package edu.rutmiit.demo.demorest.service;

import edu.rutmiit.demo.gamesapicontract.dto.*;
import edu.rutmiit.demo.gamesapicontract.exception.SkuAlreadyExistsException;
import edu.rutmiit.demo.gamesapicontract.exception.ResourceNotFoundException;
import edu.rutmiit.demo.demorest.config.RabbitMQConfig;
import edu.rutmiit.demo.demorest.storage.InMemoryStorage;
import edu.rutmiit.demo.events.GameCreatedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class GameService {

    private final InMemoryStorage storage;
    private final PublisherService publisherService;
    private final RabbitTemplate rabbitTemplate;

    public GameService(InMemoryStorage storage, @Lazy PublisherService publisherService, RabbitTemplate rabbitTemplate) {
        this.storage = storage;
        this.publisherService = publisherService;
        this.rabbitTemplate = rabbitTemplate;
    }

    public GameResponse findGameById(Long id) {
        return Optional.ofNullable(storage.games.get(id))
                .orElseThrow(() -> new ResourceNotFoundException("Game", id));
    }

    public PagedResponse<GameResponse> findAllGames(Long publisherId, int page, int size) {
        Stream<GameResponse> gamesStream = storage.games.values().stream()
                .sorted((g1, g2) -> g1.getId().compareTo(g2.getId()));

        if (publisherId != null) {
            gamesStream = gamesStream.filter(game -> game.getPublisher() != null && game.getPublisher().getId().equals(publisherId));
        }

        List<GameResponse> allGames = gamesStream.toList();

        int totalElements = allGames.size();
        int totalPages = (int) Math.ceil((double) totalElements / size);
        int fromIndex = page * size;
        int toIndex = Math.min(fromIndex + size, totalElements);

        List<GameResponse> pageContent = (fromIndex > toIndex) ? List.of() : allGames.subList(fromIndex, toIndex);

        return new PagedResponse<>(pageContent, page, size, totalElements, totalPages, page >= totalPages - 1);
    }

    public GameResponse createGame(GameRequest request) {
        validateSku(request.sku(), null);

        PublisherResponse publisher = publisherService.findById(request.publisherId());

        long id = storage.gameSequence.incrementAndGet();
        var game = new GameResponse(
                id,
                request.title(),
                request.sku(),
                publisher,
                LocalDateTime.now()
        );
        storage.games.put(id, game);

        GameCreatedEvent event = new GameCreatedEvent(
                game.getId(),
                game.getTitle(),
                publisher.getName()
        );
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY_GAME_CREATED, event);


        return game;
    }

    public GameResponse updateGame(Long id, UpdateGameRequest request) {
        GameResponse existingGame = findGameById(id);
        validateSku(request.sku(), id);

        var updatedGame = new GameResponse(
                id,
                request.title(),
                request.sku(),
                existingGame.getPublisher(),
                existingGame.getCreatedAt()
        );
        storage.games.put(id, updatedGame);
        return updatedGame;
    }

    public void deleteGame(Long id) {
        findGameById(id);
        storage.games.remove(id);
    }

    public void deleteGamesByPublisherId(Long publisherId) {
        List<Long> gameIdsToDelete = storage.games.values().stream()
                .filter(game -> game.getPublisher() != null && game.getPublisher().getId().equals(publisherId))
                .map(GameResponse::getId)
                .toList();

        gameIdsToDelete.forEach(storage.games::remove);
    }

    private void validateSku(String sku, Long currentGameId) {
        storage.games.values().stream()
                .filter(game -> game.getSku().equalsIgnoreCase(sku))
                .filter(game -> !game.getId().equals(currentGameId))
                .findAny()
                .ifPresent(game -> {
                    throw new SkuAlreadyExistsException(sku);
                });
    }
}
