package edu.rutmiit.demo.gamesapicontract.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.util.Objects;

@Relation(collectionRelation = "publishers", itemRelation = "publisher")
@Schema(description = "Издатель игр")
public class PublisherResponse extends RepresentationModel<PublisherResponse> {

    @Schema(description = "ID издателя")
    private final Long id;
    
    @Schema(description = "Название издательства")
    @JsonProperty("name")
    private final String name;

    public PublisherResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PublisherResponse that = (PublisherResponse) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id, name);
    }
}
