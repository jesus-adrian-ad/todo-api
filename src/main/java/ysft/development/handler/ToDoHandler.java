package ysft.development.handler;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import ysft.development.domain.request.CreateTaskRequest;
import ysft.development.service.ITaskService;

import static ysft.development.domain.constant.MessageConstant.REQUEST_BODY_NOT_EMPTY;

@Component
@RequiredArgsConstructor
public class ToDoHandler {

    private final ITaskService taskService;

    public Mono<ServerResponse> createTask(ServerRequest request){
        return request.bodyToMono(CreateTaskRequest.class)
                .switchIfEmpty(Mono.error(new IllegalArgumentException(REQUEST_BODY_NOT_EMPTY)))
                .flatMap(taskService::createToDoTask)
                .flatMap(response -> ServerResponse
                        .status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response)
                );
    }
}
