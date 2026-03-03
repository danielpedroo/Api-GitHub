package br.com.danielpedroo.githubusersapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class GitHubUserResponseDTO {

    private String login;

    @JsonProperty("html_url")
    private String htmlUrl;

    private String bio;

    @JsonProperty("public_repos")
    private Integer publicRepos;
}
