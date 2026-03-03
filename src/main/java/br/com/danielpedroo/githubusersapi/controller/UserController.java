package br.com.danielpedroo.githubusersapi.controller;

import br.com.danielpedroo.githubusersapi.dto.UserDTO;
import br.com.danielpedroo.githubusersapi.dto.UserRequestDTO;
import br.com.danielpedroo.githubusersapi.service.UserGitFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;


@Tag(name = "Users", description = "Operations related to user management")
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserGitFacade userGitFacade;

    public UserController(UserGitFacade userGitFacade) {
        this.userGitFacade = userGitFacade;
    }

    @Operation(summary = "Create a new user")
    @PostMapping
    public ResponseEntity<String> save(
            @RequestBody UserRequestDTO requestUser,
            @RequestParam String username) {

        return userGitFacade.saveUser(requestUser, username);
    }

    @Operation(summary = "Retrieve all users")
    @GetMapping("/getAllUsers")
    public List<UserDTO> getAllUsers() {
        return userGitFacade.findAllUsers();
    }

    @Operation(summary = "Find user by ID")
    @GetMapping("/{id}")
    public UserDTO findByIdUser(@PathVariable Integer id) {
        return userGitFacade.findByIdUser(id);
    }

    @Operation(summary = "Update an existing user")
    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(
            @PathVariable Integer id,
            @RequestBody UserRequestDTO requestUser) {

        return userGitFacade.updateUser(id, requestUser);
    }

    @Operation(summary = "Delete a user")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
        return userGitFacade.deleteUser(id);
    }
}