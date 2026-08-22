package ysft.development.dummy;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import ysft.development.domain.request.DummyRequest;

@Service
public class DummyService implements IDummyService {

    @Override
    public Mono<String> returnMessage(DummyRequest payload){
        return Mono.just("Input: " + payload.message());
    }
}
