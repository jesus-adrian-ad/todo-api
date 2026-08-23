package ysft.development.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ysft.development.domain.entity.TaskEntity;
import ysft.development.domain.request.CreateTaskRequest;

import java.time.LocalDateTime;

@Mapper(
        componentModel = "spring",
        imports = {
                LocalDateTime.class
        }
)
public interface IToDoMapper {

    @Mapping(target = "status", constant = "ToDo")
    @Mapping(target = "createdAt", expression = "java(LocalDateTime.now())")
    @Mapping(target = "updatedAt", expression = "java(LocalDateTime.now())")
    TaskEntity mapToEntity(CreateTaskRequest input);
}
