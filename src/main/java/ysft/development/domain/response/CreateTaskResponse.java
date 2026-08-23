package ysft.development.domain.response;

import java.time.LocalDateTime;

public record CreateTaskResponse(int status, String message, LocalDateTime timestamp) {
}
