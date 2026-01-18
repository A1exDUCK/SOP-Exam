package edu.rutmiit.demo.gamesapicontract.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Запрос на создание игры")
public record GameRequest(
        @Schema(description = "Название игры", example = "FIFA 24")
        @NotBlank(message = "Название не может быть пустым")
        String title,
        
        @Schema(description = "SKU (артикул) игры", example = "SKU-FIFA24-001")
        @JsonProperty("sku")
        @Size(min = 10, max = 20, message = "SKU должен содержать от 10 до 20 символов")
        String sku,
        
        @Schema(description = "ID издателя", example = "1")
        @JsonProperty("publisherId")
        @NotNull(message = "ID издателя не может быть пустым")
        Long publisherId
) {}
