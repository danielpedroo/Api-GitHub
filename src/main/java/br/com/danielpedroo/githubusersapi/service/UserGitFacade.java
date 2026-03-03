package br.com.danielpedroo.githubusersapi.service;

import br.com.danielpedroo.githubusersapi.dto.UserDTO;
import br.com.danielpedroo.githubusersapi.dto.UserRequestDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserGitFacade {

    List<UserDTO> findAllUsers();

    UserDTO findByIdUser(Integer id);

    ResponseEntity<String> saveUser(UserRequestDTO requestUser, String username);

    ResponseEntity<String> updateUser(Integer id, UserRequestDTO requestUser);

    ResponseEntity<String> deleteUser(Integer id);
}
