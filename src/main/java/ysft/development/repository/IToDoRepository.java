package ysft.development.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import ysft.development.domain.entity.TaskEntity;

import java.util.UUID;

@Repository
public interface IToDoRepository extends ReactiveCrudRepository<TaskEntity, UUID> {
}
