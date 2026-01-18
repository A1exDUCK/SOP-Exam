package edu.rutmiit.demo.demorest.graphql;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsMutation;
import com.netflix.graphql.dgs.DgsQuery;
import com.netflix.graphql.dgs.InputArgument;
import edu.rutmiit.demo.gamesapicontract.dto.PublisherRequest;
import edu.rutmiit.demo.gamesapicontract.dto.PublisherResponse;
import edu.rutmiit.demo.demorest.service.PublisherService;

import java.util.List;
import java.util.Map;

@DgsComponent
public class PublisherDataFetcher {

    private final PublisherService publisherService;

    public PublisherDataFetcher(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @DgsQuery
    public List<PublisherResponse> publishers() {
        return publisherService.findAll();
    }

    @DgsQuery
    public PublisherResponse publisherById(@InputArgument Long id) {
        return publisherService.findById(id);
    }

    @DgsMutation
    public PublisherResponse createPublisher(@InputArgument("input") Map<String, String> input) {
        PublisherRequest request = new PublisherRequest(input.get("name"));
        return publisherService.create(request);
    }

    @DgsMutation
    public PublisherResponse updatePublisher(@InputArgument Long id, @InputArgument("input") Map<String, String> input) {
        PublisherRequest request = new PublisherRequest(input.get("name"));
        return publisherService.update(id, request);
    }

    @DgsMutation
    public Long deletePublisher(@InputArgument Long id) {
        publisherService.delete(id);
        return id;
    }
}
