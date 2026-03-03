package br.com.danielpedroo.githubusersapi.repository;

import br.com.danielpedroo.githubusersapi.entities.GitHubUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GitHubRepository extends JpaRepository<GitHubUser, Integer> { }
