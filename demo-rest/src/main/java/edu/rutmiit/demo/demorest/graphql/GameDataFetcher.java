package edu.rutmiit.demo.demorest.graphql;

import com.netflix.graphql.dgs.*;
import edu.rutmiit.demo.gamesapicontract.dto.*;
import edu.rutmiit.demo.demorest.service.GameService;
import graphql.schema.DataFetchingEnvironment;

import java.util.Map;

@DgsComponent
public class GameDataFetcher {

    private final GameService gameService;

    public GameDataFetcher(GameService gameService) {
        this.gameService = gameService;
    }

    @DgsQuery
    public GameResponse gameById(@InputArgument Long id) {
        return gameService.findGameById(id);
    }

    @DgsQuery
    public PagedResponse<GameResponse> games(@InputArgument Long publisherId, @InputArgument int page, @InputArgument int size) {
        return gameService.findAllGames(publisherId, page, size);
    }

    @DgsData(parentType = "Game", field = "publisher")
    public PublisherResponse publisher(DataFetchingEnvironment dfe) {
        GameResponse game = dfe.getSource();
        return game.getPublisher();
    }

    @DgsMutation
    public GameResponse createGame(@InputArgument("input") Map<String, Object> input) {
        GameRequest request = new GameRequest(
                (String) input.get("title"),
                (String) input.get("sku"),
                Long.parseLong(input.get("publisherId").toString())
        );
        return gameService.createGame(request);
    }

    @DgsMutation
    public GameResponse updateGame(@InputArgument Long id, @InputArgument("input") Map<String, String> input) {
        UpdateGameRequest request = new UpdateGameRequest(
                input.get("title"),
                input.get("sku")
        );
        return gameService.updateGame(id, request);
    }

    @DgsMutation
    public Long deleteGame(@InputArgument Long id) {
        gameService.deleteGame(id);
        return id;
    }
}

