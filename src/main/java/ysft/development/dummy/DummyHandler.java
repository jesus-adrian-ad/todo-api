package ysft.development.dummy;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import ysft.development.domain.request.DummyRequest;

@Component
public class DummyHandler {

    private final IDummyService dummyService;

    public DummyHandler(IDummyService dummyService){
        this.dummyService = dummyService;
    }

    public Mono<ServerResponse> dummyHandler(ServerRequest serverRequest){
        return serverRequest.bodyToMono(DummyRequest.class)
                .switchIfEmpty(Mono.error(new Throwable("000 - Payload is empty")))
                .flatMap(dummyService::returnMessage)
                .flatMap(response -> ServerResponse
                        .status(HttpStatus.OK)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response)
                );
    }
}
