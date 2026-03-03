package br.com.danielpedroo.githubusersapi.dto;

public record GitHubUserDTO(
        String username,
        Integer publicRepos,
        String profileUrl,
        String bio
) {}
