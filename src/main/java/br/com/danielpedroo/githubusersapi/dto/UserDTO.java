package br.com.danielpedroo.githubusersapi.dto;

import java.util.List;

public record UserDTO(
        Integer id,
        String firstName,
        String lastName,
        List<GitHubUserDTO> githubUsers
) {}
