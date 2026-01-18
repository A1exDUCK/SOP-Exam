package edu.rutmiit.demo.demorest.assemblers;

import edu.rutmiit.demo.gamesapicontract.dto.PublisherResponse;
import edu.rutmiit.demo.demorest.controllers.GameController;
import edu.rutmiit.demo.demorest.controllers.PublisherController;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class PublisherModelAssembler implements RepresentationModelAssembler<PublisherResponse, EntityModel<PublisherResponse>> {

    @Override
    public EntityModel<PublisherResponse> toModel(PublisherResponse publisher) {
        return EntityModel.of(publisher,
                linkTo(methodOn(PublisherController.class).getPublisherById(publisher.getId())).withSelfRel(),
                linkTo(methodOn(GameController.class).getAllGames(publisher.getId(), 0, 10)).withRel("games"),
                linkTo(methodOn(PublisherController.class).getAllPublishers()).withRel("collection")
        );
    }

    @Override
    public CollectionModel<EntityModel<PublisherResponse>> toCollectionModel(Iterable<? extends PublisherResponse> entities) {
        return RepresentationModelAssembler.super.toCollectionModel(entities)
                .add(linkTo(methodOn(PublisherController.class).getAllPublishers()).withSelfRel());
    }
}
