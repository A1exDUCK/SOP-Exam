package edu.rutmiit.demo.demorest.assemblers;

import edu.rutmiit.demo.gamesapicontract.dto.GameResponse;
import edu.rutmiit.demo.demorest.controllers.GameController;
import edu.rutmiit.demo.demorest.controllers.PublisherController;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class GameModelAssembler implements RepresentationModelAssembler<GameResponse, EntityModel<GameResponse>> {

    @Override
    public EntityModel<GameResponse> toModel(GameResponse game) {
        return EntityModel.of(game,
                linkTo(methodOn(GameController.class).getGameById(game.getId())).withSelfRel(),
                linkTo(methodOn(PublisherController.class).getPublisherById(game.getPublisher().getId())).withRel("publisher"),
                linkTo(methodOn(GameController.class).getAllGames(null, 0, 10)).withRel("collection")
        );
    }
}
