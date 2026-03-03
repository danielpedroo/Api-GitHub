package br.com.danielpedroo.githubusersapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record UserRequestDTO(

        @Schema(description = "User first name", example = "Daniel")
        String firstName,

        @Schema(description = "User last name", example = "Pedro")
        String lastName

) {}