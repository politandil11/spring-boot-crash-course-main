package com.amigoscode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Main Spring Boot application and REST controller that exposes a simple endpoint.
 * <p>
 * This class boots the Spring application and provides a single GET endpoint that
 * returns a plain text "Hello World" message.
 */
@SpringBootApplication
@RestController
public class Application {

    /**
     * Application entry point.
     *
     * <p>Starts the Spring Boot application using the provided command-line arguments.
     *
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    /**
     * GET endpoint that returns a plain text greeting.
     *
     * <p>Mapped to the root path, this endpoint responds with a simple "Hello World Spring Boot"
     * message. OpenAPI annotations provide metadata for API documentation.
     *
     * @return a plain text greeting message
     */
    @Operation(summary = "Hello World endpoint", description = "Returns a Hello World string")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successful response", content = @Content(mediaType = "text/plain", schema = @Schema(implementation = String.class))),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public String helloWorld() {
        return "Hello World Spring Boot";
    }

}