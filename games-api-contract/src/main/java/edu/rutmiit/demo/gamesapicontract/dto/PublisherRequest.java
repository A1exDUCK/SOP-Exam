package edu.rutmiit.demo.gamesapicontract.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Запрос на создание издателя")
public record PublisherRequest(
        @Schema(description = "Название издательства", example = "Electronic Arts")
        @JsonProperty("name")
        @NotBlank(message = "Название издательства не может быть пустым") 
        String name
) {}
