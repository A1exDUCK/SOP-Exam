package edu.rutmiit.demo.demorest.service;

import edu.rutmiit.demo.gamesapicontract.dto.PublisherRequest;
import edu.rutmiit.demo.gamesapicontract.dto.PublisherResponse;
import edu.rutmiit.demo.gamesapicontract.exception.ResourceNotFoundException;
import edu.rutmiit.demo.demorest.storage.InMemoryStorage;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PublisherService {
    private final InMemoryStorage storage;
    private final GameService gameService;

    public PublisherService(InMemoryStorage storage, @Lazy GameService gameService) {
        this.storage = storage;
        this.gameService = gameService;
    }

    public List<PublisherResponse> findAll() {
        return storage.publishers.values().stream().toList();
    }

    public PublisherResponse findById(Long id) {
        return Optional.ofNullable(storage.publishers.get(id))
                .orElseThrow(() -> new ResourceNotFoundException("Publisher", id));
    }

    public PublisherResponse create(PublisherRequest request) {
        long id = storage.publisherSequence.incrementAndGet();
        PublisherResponse publisher = new PublisherResponse(id, request.name());
        storage.publishers.put(id, publisher);
        return publisher;
    }

    public PublisherResponse update(Long id, PublisherRequest request) {
        findById(id);
        PublisherResponse updatedPublisher = new PublisherResponse(id, request.name());
        storage.publishers.put(id, updatedPublisher);
        return updatedPublisher;
    }

    public void delete(Long id) {
        findById(id);

        gameService.deleteGamesByPublisherId(id);

        storage.publishers.remove(id);
    }
}
