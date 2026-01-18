package edu.rutmiit.demo.demorest.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import edu.rutmiit.demo.demorest.controllers.GameController;
import edu.rutmiit.demo.demorest.controllers.PublisherController;

@RestController
@RequestMapping("/api")
@Tag(name = "root", description = "Корневой endpoint API проката игр")
public class RootController {

    @Operation(summary = "Получить корневой ресурс API", description = "Возвращает ссылки на основные разделы API")
    @GetMapping
    public RepresentationModel<?> getRoot() {
        RepresentationModel<?> rootModel = new RepresentationModel<>();
        rootModel.add(
                linkTo(methodOn(PublisherController.class).getAllPublishers()).withRel("publishers"),
                linkTo(methodOn(GameController.class).getAllGames(null, 0, 10)).withRel("games")
        );
        return rootModel;
    }
}
