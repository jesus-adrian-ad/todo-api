package ysft.development.dummy;


import reactor.core.publisher.Mono;
import ysft.development.domain.request.DummyRequest;

public interface IDummyService {

    Mono<String> returnMessage(DummyRequest payload);
}
