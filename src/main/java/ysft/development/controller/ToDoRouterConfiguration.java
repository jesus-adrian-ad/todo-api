package ysft.development.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;
import ysft.development.domain.request.CreateTaskRequest;
import ysft.development.domain.response.CreateTaskResponse;
import ysft.development.handler.ToDoHandler;

import static ysft.development.domain.constant.UriConstant.CREATE_TASK_PATH;

@Configuration
public class ToDoRouterConfiguration {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    method = RequestMethod.POST,
                    beanClass = ToDoHandler.class,
                    beanMethod = "createTask",
                    path = CREATE_TASK_PATH,
                    operation = @Operation(
                            operationId = "Create Task",
                            description = "Endpoint for create a task into ToDo API",
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(
                                            mediaType = "application/json",
                                            schema = @Schema(
                                                    implementation = CreateTaskRequest.class
                                            )
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "201",
                                            description = "Created",
                                            content = @Content(
                                                    mediaType = "application/json",
                                                    schema = @Schema(
                                                            implementation = CreateTaskResponse.class
                                                    )
                                            )
                                    )
                            }
                    )
            )
    })

    public RouterFunction<ServerResponse> taskRouter(ToDoHandler handler){
        return RouterFunctions.route()
                .POST(CREATE_TASK_PATH, handler::createTask)
                .build();
    }

}
