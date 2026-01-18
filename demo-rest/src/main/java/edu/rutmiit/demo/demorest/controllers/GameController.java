package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.gamesapicontract.dto.GameRequest;
import edu.rutmiit.demo.gamesapicontract.dto.GameResponse;
import edu.rutmiit.demo.gamesapicontract.dto.PagedResponse;
import edu.rutmiit.demo.gamesapicontract.dto.UpdateGameRequest;
import edu.rutmiit.demo.gamesapicontract.endpoints.GameApi;
import edu.rutmiit.demo.demorest.assemblers.GameModelAssembler;
import edu.rutmiit.demo.demorest.service.GameService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GameController implements GameApi {

    private final GameService gameService;
    private final GameModelAssembler gameModelAssembler;
    private final PagedResourcesAssembler<GameResponse> pagedResourcesAssembler;

    public GameController(GameService gameService, GameModelAssembler gameModelAssembler, PagedResourcesAssembler<GameResponse> pagedResourcesAssembler) {
        this.gameService = gameService;
        this.gameModelAssembler = gameModelAssembler;
        this.pagedResourcesAssembler = pagedResourcesAssembler;
    }

    @Override
    public EntityModel<GameResponse> getGameById(Long id) {
        GameResponse game = gameService.findGameById(id);
        return gameModelAssembler.toModel(game);
    }

    @Override
    public PagedModel<EntityModel<GameResponse>> getAllGames(Long publisherId, int page, int size) {
        PagedResponse<GameResponse> pagedResponse = gameService.findAllGames(publisherId, page, size);
        Page<GameResponse> gamePage = new PageImpl<>(
                pagedResponse.content(),
                PageRequest.of(pagedResponse.pageNumber(), pagedResponse.pageSize()),
                pagedResponse.totalElements()
        );

        return pagedResourcesAssembler.toModel(gamePage, gameModelAssembler);
    }

    @Override
    public ResponseEntity<EntityModel<GameResponse>> createGame(GameRequest request) {
        GameResponse createdGame = gameService.createGame(request);
        EntityModel<GameResponse> entityModel = gameModelAssembler.toModel(createdGame);

        return ResponseEntity
                .created(entityModel.getRequiredLink("self").toUri())
                .body(entityModel);
    }

    @Override
    public EntityModel<GameResponse> updateGame(Long id, UpdateGameRequest request) {
        GameResponse updatedGame = gameService.updateGame(id, request);
        return gameModelAssembler.toModel(updatedGame);
    }

    @Override
    public void deleteGame(Long id) {
        gameService.deleteGame(id);
    }
}
