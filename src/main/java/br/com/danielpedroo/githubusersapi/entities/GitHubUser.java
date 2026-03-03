package br.com.danielpedroo.githubusersapi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "github_user")
public class GitHubUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "git_user_id")
    private Integer id;

    @Column(name = "git_user_name", nullable = false)
    private String username;

    @Column(name = "git_user_public_repos")
    private Integer publicRepos;

    @Column(name = "git_user_url")
    private String profileUrl;

    @Column(name = "git_user_bio")
    private String bio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
