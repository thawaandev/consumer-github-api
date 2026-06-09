package com.thawanlc.consumer_github.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thawanlc.consumer_github.dto.RepositoryResponse;
import com.thawanlc.consumer_github.service.GithubService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;


@RestController
@RequestMapping("/v1")
public class GithubController {

    private GithubService githubService;

    public GithubController(GithubService githubService) {
        this.githubService = githubService;
    }
    

    @GetMapping("/repos")
    public ResponseEntity<List<RepositoryResponse>> listRepositories(@RequestHeader("token") String token) {



        var repositories = githubService.listRepositories(
            "Bearer " + token,
            null,
            "public"
        );
        return ResponseEntity.ok(repositories);
    }

}
