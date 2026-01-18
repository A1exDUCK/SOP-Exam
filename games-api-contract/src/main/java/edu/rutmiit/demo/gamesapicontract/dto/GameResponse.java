package edu.rutmiit.demo.gamesapicontract.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDateTime;
import java.util.Objects;

@Relation(collectionRelation = "games", itemRelation = "game")
@Schema(description = "Игра для проката")
public class GameResponse extends RepresentationModel<GameResponse> {

    @Schema(description = "ID игры")
    private final Long id;
    
    @Schema(description = "Название игры")
    private final String title;
    
    @Schema(description = "SKU (артикул) игры")
    @JsonProperty("sku")
    private final String sku;
    
    @Schema(description = "Издатель игры")
    @JsonProperty("publisher")
    private final PublisherResponse publisher;
    
    @Schema(description = "Дата добавления в каталог")
    private final LocalDateTime createdAt;

    public GameResponse(Long id, String title, String sku, PublisherResponse publisher, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.sku = sku;
        this.publisher = publisher;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    @JsonProperty("sku")
    public String getSku() {
        return sku;
    }

    @JsonProperty("publisher")
    public PublisherResponse getPublisher() {
        return publisher;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        GameResponse that = (GameResponse) o;
        return Objects.equals(id, that.id) && Objects.equals(title, that.title) && Objects.equals(sku, that.sku) && Objects.equals(publisher, that.publisher) && Objects.equals(createdAt, that.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id, title, sku, publisher, createdAt);
    }
}
