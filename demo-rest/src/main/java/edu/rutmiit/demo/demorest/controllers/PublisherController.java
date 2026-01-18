package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.gamesapicontract.dto.PublisherRequest;
import edu.rutmiit.demo.gamesapicontract.dto.PublisherResponse;
import edu.rutmiit.demo.gamesapicontract.endpoints.PublisherApi;
import edu.rutmiit.demo.demorest.assemblers.PublisherModelAssembler;
import edu.rutmiit.demo.demorest.service.PublisherService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PublisherController implements PublisherApi {

    private final PublisherService publisherService;
    private final PublisherModelAssembler publisherModelAssembler;

    public PublisherController(PublisherService publisherService, PublisherModelAssembler publisherModelAssembler) {
        this.publisherService = publisherService;
        this.publisherModelAssembler = publisherModelAssembler;
    }

    @Override
    public CollectionModel<EntityModel<PublisherResponse>> getAllPublishers() {
        List<PublisherResponse> publishers = publisherService.findAll();
        return publisherModelAssembler.toCollectionModel(publishers);
    }

    @Override
    public EntityModel<PublisherResponse> getPublisherById(Long id) {
        PublisherResponse publisher = publisherService.findById(id);
        return publisherModelAssembler.toModel(publisher);
    }

    @Override
    public ResponseEntity<EntityModel<PublisherResponse>> createPublisher(PublisherRequest request) {
        PublisherResponse createdPublisher = publisherService.create(request);
        EntityModel<PublisherResponse> entityModel = publisherModelAssembler.toModel(createdPublisher);

        return ResponseEntity
                .created(entityModel.getRequiredLink("self").toUri())
                .body(entityModel);
    }

    @Override
    public EntityModel<PublisherResponse> updatePublisher(Long id, PublisherRequest request) {
        PublisherResponse updatedPublisher = publisherService.update(id, request);
        return publisherModelAssembler.toModel(updatedPublisher);
    }

    @Override
    public void deletePublisher(Long id) {
        publisherService.delete(id);
    }
}
