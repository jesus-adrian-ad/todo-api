package ysft.development.domain.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import ysft.development.domain.enums.TaskPriority;

import java.time.LocalDateTime;

public record CreateTaskRequest(
        @NotBlank
        @Size(max = 150)
        String title,

        @Size(max = 1000)
        String description,

        @FutureOrPresent
        LocalDateTime dueDate,

        TaskPriority priority
) {
}
