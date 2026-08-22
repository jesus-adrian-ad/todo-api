package ysft.development.dummy;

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
import ysft.development.domain.request.DummyRequest;

@Configuration
public class DummyRouterConfiguration {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/v1/api/dummy/",
                    method = RequestMethod.POST,
                    beanClass = DummyHandler.class,
                    beanMethod = "dummyHandler",
                    operation = @Operation(
                            operationId = "returnMessage",
                            description = "Return a Dummy Message",
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(
                                            schema = @Schema(
                                                    implementation = DummyRequest.class
                                            )
                                    )

                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "OK",
                                            content = @Content(
                                                    schema = @Schema(
                                                            implementation = String.class
                                                    )
                                            )
                                    )
                            })
            )
    })


    public RouterFunction<ServerResponse> dummyRoutes(DummyHandler handler){
        return RouterFunctions.route()
                .POST("/v1/api/dummy/", handler::dummyHandler)
                .build();
    }
}
