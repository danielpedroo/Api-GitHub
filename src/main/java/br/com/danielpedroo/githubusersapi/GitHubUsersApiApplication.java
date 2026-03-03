package br.com.danielpedroo.githubusersapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class GitHubUsersApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(GitHubUsersApiApplication.class, args);
    }

}
