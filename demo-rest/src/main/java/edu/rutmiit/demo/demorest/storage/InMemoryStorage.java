package edu.rutmiit.demo.demorest.storage;

import edu.rutmiit.demo.gamesapicontract.dto.PublisherResponse;
import edu.rutmiit.demo.gamesapicontract.dto.GameResponse;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InMemoryStorage {
    public final Map<Long, PublisherResponse> publishers = new ConcurrentHashMap<>();
    public final Map<Long, GameResponse> games = new ConcurrentHashMap<>();

    public final AtomicLong publisherSequence = new AtomicLong(0);
    public final AtomicLong gameSequence = new AtomicLong(0);

    @PostConstruct
    public void init() {
        PublisherResponse publisher1 = new PublisherResponse(publisherSequence.incrementAndGet(), "Electronic Arts");
        PublisherResponse publisher2 = new PublisherResponse(publisherSequence.incrementAndGet(), "Ubisoft");
        PublisherResponse publisher3 = new PublisherResponse(publisherSequence.incrementAndGet(), "Rockstar Games");
        PublisherResponse publisher4 = new PublisherResponse(publisherSequence.incrementAndGet(), "CD Projekt");
        publishers.put(publisher1.getId(), publisher1);
        publishers.put(publisher2.getId(), publisher2);
        publishers.put(publisher3.getId(), publisher3);
        publishers.put(publisher4.getId(), publisher4);

        long gameId1 = gameSequence.incrementAndGet();
        games.put(gameId1, new GameResponse(gameId1, "FIFA 24", "SKU-FIFA24-001", publisher1, LocalDateTime.now()));

        long gameId2 = gameSequence.incrementAndGet();
        games.put(gameId2, new GameResponse(gameId2, "Assassin's Creed Valhalla", "SKU-ACV-002", publisher2, LocalDateTime.now()));

        long gameId3 = gameSequence.incrementAndGet();
        games.put(gameId3, new GameResponse(gameId3, "Grand Theft Auto V", "SKU-GTA5-003", publisher3, LocalDateTime.now()));

        long gameId4 = gameSequence.incrementAndGet();
        games.put(gameId4, new GameResponse(gameId4, "The Witcher 3: Wild Hunt", "SKU-W3-004", publisher4, LocalDateTime.now()));

        long gameId5 = gameSequence.incrementAndGet();
        games.put(gameId5, new GameResponse(gameId5, "Cyberpunk 2077", "SKU-CP77-005", publisher4, LocalDateTime.now()));

        long gameId6 = gameSequence.incrementAndGet();
        games.put(gameId6, new GameResponse(gameId6, "Red Dead Redemption 2", "SKU-RDR2-006", publisher3, LocalDateTime.now()));
    }
}
