package br.com.danielpedroo.githubusersapi.service;

import br.com.danielpedroo.githubusersapi.dto.GitHubUserResponseDTO;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "githubApi",
        url = "https://api.github.com/users"
)
public interface GitHubApi {

    @GetMapping("/{username}")
    GitHubUserResponseDTO getGitHubUser(@PathVariable String username);
}
