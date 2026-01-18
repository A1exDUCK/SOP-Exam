package edu.rutmiit.demo.gamesapicontract.endpoints;

import edu.rutmiit.demo.gamesapicontract.dto.PublisherRequest;
import edu.rutmiit.demo.gamesapicontract.dto.PublisherResponse;
import edu.rutmiit.demo.gamesapicontract.dto.StatusResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "publishers", description = "API для работы с издателями игр")
@RequestMapping("/api/publishers")
public interface PublisherApi {

    @Operation(summary = "Получить всех издателей", operationId = "getAllPublishers")
    @ApiResponse(responseCode = "200", description = "Список издателей")
    @GetMapping
    CollectionModel<EntityModel<PublisherResponse>> getAllPublishers();

    @Operation(summary = "Получить издателя по ID", operationId = "getPublisherById")
    @ApiResponse(responseCode = "200", description = "Издатель найден")
    @ApiResponse(responseCode = "404", description = "Издатель не найден", content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    @GetMapping("/{id}")
    EntityModel<PublisherResponse> getPublisherById(@Parameter(description = "ID издателя") @PathVariable Long id);

    @Operation(summary = "Добавить нового издателя", operationId = "createPublisher")
    @ApiResponse(responseCode = "201", description = "Издатель успешно добавлен")
    @ApiResponse(responseCode = "400", description = "Невалидный запрос", content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<PublisherResponse>> createPublisher(@Valid @RequestBody PublisherRequest request);

    @Operation(summary = "Обновить информацию об издателе", operationId = "updatePublisher")
    @ApiResponse(responseCode = "200", description = "Издатель обновлен")
    @ApiResponse(responseCode = "404", description = "Издатель не найден", content = @Content(schema = @Schema(implementation = StatusResponse.class)))
    @PutMapping("/{id}")
    EntityModel<PublisherResponse> updatePublisher(@Parameter(description = "ID издателя") @PathVariable Long id, @Valid @RequestBody PublisherRequest request);

    @Operation(summary = "Удалить издателя", operationId = "deletePublisher")
    @ApiResponse(responseCode = "204", description = "Издатель удален")
    @ApiResponse(responseCode = "404", description = "Издатель не найден")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deletePublisher(@Parameter(description = "ID издателя") @PathVariable Long id);
}
