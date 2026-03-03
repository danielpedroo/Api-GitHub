package br.com.danielpedroo.githubusersapi.handler;

import br.com.danielpedroo.githubusersapi.dto.*;
import br.com.danielpedroo.githubusersapi.entities.*;

import java.util.List;

public class UserMapper {

    public static UserDTO toDTO(User user) {

        List<GitHubUserDTO> githubUsers = user.getGithubUsers()
                .stream()
                .map(g -> new GitHubUserDTO(
                        g.getUsername(),
                        g.getPublicRepos(),
                        g.getProfileUrl(),
                        g.getBio()
                ))
                .toList();

        return new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                githubUsers
        );
    }
}
