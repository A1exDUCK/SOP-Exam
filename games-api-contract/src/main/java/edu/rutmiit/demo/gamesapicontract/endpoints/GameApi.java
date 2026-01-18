package edu.rutmiit.demo.gamesapicontract.endpoints;

import edu.rutmiit.demo.gamesapicontract.dto.GameRequest;
import edu.rutmiit.demo.gamesapicontract.dto.GameResponse;
import edu.rutmiit.demo.gamesapicontract.dto.UpdateGameRequest;
import edu.rutmiit.demo.gamesapicontract.dto.PagedResponse;
import edu.rutmiit.demo.gamesapicontract.dto.StatusResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "games", description = "API для работы с играми (прокат дисков)")
@RequestMapping("/api/games")
public interface GameApi {

    @Operation(summary = "Получить игру по ID", operationId = "getGameById")
    @ApiResponse(responseCode = "200", description = "Игра найдена")
    @ApiResponse(responseCode = "404", description = "Игра не найдена", content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    @GetMapping("/{id}")
    EntityModel<GameResponse> getGameById(@Parameter(description = "ID игры") @PathVariable("id") Long id);

    @Operation(summary = "Получить список всех игр с фильтрацией и пагинацией", operationId = "getAllGames")
    @ApiResponse(responseCode = "200", description = "Список игр")
    @GetMapping
    PagedModel<EntityModel<GameResponse>> getAllGames(
            @Parameter(description = "Фильтр по ID издателя") @RequestParam(required = false) Long publisherId,
            @Parameter(description = "Номер страницы (0..N)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size
    );

    @Operation(summary = "Добавить новую игру в каталог", operationId = "createGame")
    @ApiResponse(responseCode = "201", description = "Игра успешно добавлена")
    @ApiResponse(responseCode = "400", description = "Невалидный запрос", content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    @ApiResponse(responseCode = "409", description = "Игра с таким SKU уже существует", content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<GameResponse>> createGame(@Valid @RequestBody GameRequest request);

    @Operation(summary = "Обновить информацию об игре по ID", operationId = "updateGame")
    @ApiResponse(responseCode = "200", description = "Игра успешно обновлена")
    @ApiResponse(responseCode = "404", description = "Игра не найдена", content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    @ApiResponse(responseCode = "409", description = "Игра с таким SKU уже существует", content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    @PutMapping("/{id}")
    EntityModel<GameResponse> updateGame(@Parameter(description = "ID игры") @PathVariable Long id, @Valid @RequestBody UpdateGameRequest request);

    @Operation(summary = "Удалить игру из каталога по ID", operationId = "deleteGame")
    @ApiResponse(responseCode = "204", description = "Игра успешно удалена")
    @ApiResponse(responseCode = "404", description = "Игра не найдена")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteGame(@Parameter(description = "ID игры") @PathVariable Long id);
}
