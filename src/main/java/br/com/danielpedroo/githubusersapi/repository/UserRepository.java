package br.com.danielpedroo.githubusersapi.repository;

import br.com.danielpedroo.githubusersapi.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    @Query("""
        SELECT DISTINCT u
        FROM User u
        LEFT JOIN FETCH u.githubUsers
    """)
    List<User> findAllWithGitHubUsers();

    @Query("""
        SELECT u
        FROM User u
        LEFT JOIN FETCH u.githubUsers
        WHERE u.id = :id
    """)
    Optional<User> findByIdWithGitHubUsers(@Param("id") Integer id);
}
