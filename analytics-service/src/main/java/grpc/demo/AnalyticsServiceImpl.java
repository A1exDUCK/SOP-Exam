package grpc.demo;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class AnalyticsServiceImpl extends AnalyticsServiceGrpc.AnalyticsServiceImplBase {

    @Override
    public void calculateGameRating(GameRatingRequest request, StreamObserver<GameRatingResponse> responseObserver) {
        double score = 1.0 + (Math.random() * 9.0);
        score = Math.round(score * 10.0) / 10.0;
        
        String verdict;
        if (score <= 3.0) {
            verdict = "Мусор";
        } else if (score <= 5.0) {
            verdict = "Проходняк";
        } else if (score <= 7.5) {
            verdict = "Похвально";
        } else {
            verdict = "Изумительно";
        }

        GameRatingResponse response = GameRatingResponse.newBuilder()
                .setGameId(request.getGameId())
                .setRatingScore(score)
                .setVerdict(verdict)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
