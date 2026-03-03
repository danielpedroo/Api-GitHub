package br.com.danielpedroo.githubusersapi.service.impl;
import br.com.danielpedroo.githubusersapi.dto.GitHubUserResponseDTO;
import br.com.danielpedroo.githubusersapi.dto.UserDTO;
import br.com.danielpedroo.githubusersapi.dto.UserRequestDTO;
import br.com.danielpedroo.githubusersapi.entities.GitHubUser;
import br.com.danielpedroo.githubusersapi.entities.User;
import br.com.danielpedroo.githubusersapi.exception.UserNotFoundException;
import br.com.danielpedroo.githubusersapi.handler.UserMapper;
import br.com.danielpedroo.githubusersapi.repository.GitHubRepository;
import br.com.danielpedroo.githubusersapi.repository.UserRepository;
import br.com.danielpedroo.githubusersapi.service.GitHubApi;
import br.com.danielpedroo.githubusersapi.service.UserGitFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GitHubServiceImpl implements UserGitFacade {

    @Autowired
    private GitHubApi gitHubApi;

    @Autowired
    private GitHubRepository gitHubRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserDTO> findAllUsers() {
        return userRepository.findAllWithGitHubUsers()
                .stream()
                .map(UserMapper::toDTO)
                .toList();
    }

    @Override
    public UserDTO findByIdUser(Integer id) {

        User user = userRepository.findByIdWithGitHubUsers(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return UserMapper.toDTO(user);
    }

    @Override
    public ResponseEntity<String> saveUser(UserRequestDTO requestUser, String username) {

        GitHubUserResponseDTO gitHubResponse = gitHubApi.getGitHubUser(username);

        if (gitHubResponse == null) {
            throw new UserNotFoundException("User not found");
        }

        User user = new User();
        user.setFirstName(requestUser.firstName());
        user.setLastName(requestUser.lastName());

        User savedUser = userRepository.save(user);

        GitHubUser gitHubUser = new GitHubUser();
        gitHubUser.setUsername(gitHubResponse.getLogin());
        gitHubUser.setPublicRepos(gitHubResponse.getPublicRepos());
        gitHubUser.setProfileUrl(gitHubResponse.getHtmlUrl());
        gitHubUser.setBio(gitHubResponse.getBio());
        gitHubUser.setUser(savedUser);

        gitHubRepository.save(gitHubUser);

        return ResponseEntity.status(HttpStatus.CREATED).body("user created successfully");
    }

    @Override
    public ResponseEntity<String> updateUser(Integer id, UserRequestDTO requestUser) {

        User updatedUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        updatedUser.setFirstName(requestUser.firstName());
        updatedUser.setLastName(requestUser.lastName());

        userRepository.save(updatedUser);

        return ResponseEntity.status(HttpStatus.OK).body("User updated successfully.");
    }

    @Override
    public ResponseEntity<String> deleteUser(Integer id) {

        User user = userRepository.findByIdWithGitHubUsers(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        userRepository.delete(user);

        return ResponseEntity.status(HttpStatus.OK).body("User successfully deleted.");
    }
}
