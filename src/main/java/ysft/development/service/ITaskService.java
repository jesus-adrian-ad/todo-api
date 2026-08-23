package ysft.development.service;

import reactor.core.publisher.Mono;
import ysft.development.domain.request.CreateTaskRequest;
import ysft.development.domain.response.CreateTaskResponse;

public interface ITaskService {

    Mono<CreateTaskResponse> createToDoTask(CreateTaskRequest payload);
}
