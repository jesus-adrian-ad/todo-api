package ysft.development.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;
import ysft.development.domain.entity.TaskEntity;
import ysft.development.domain.request.CreateTaskRequest;
import ysft.development.domain.response.CreateTaskResponse;
import ysft.development.mapper.IToDoMapper;
import ysft.development.repository.IToDoRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskService implements ITaskService{

    private final IToDoMapper toDoMapper;
    private final IToDoRepository toDoRepository;

    @Override
    @Transactional
    public Mono<CreateTaskResponse> createToDoTask(CreateTaskRequest payload){
        log.info("Init Service");
        TaskEntity entity = toDoMapper.mapToEntity(payload);

        log.info("Starting saving process, db_input={}", entity);

        return toDoRepository.save(entity)
                .map(ignored -> new CreateTaskResponse(
                        HttpStatus.CREATED.value(),
                        "Task Created Successfully",
                        LocalDateTime.now()
                        )
                )
                .doOnSuccess(success -> log.info("Service finished Successfully"))
                .doOnError(throwable -> log.error("Exception occurred: message={}", throwable.getMessage()));
    }
}
