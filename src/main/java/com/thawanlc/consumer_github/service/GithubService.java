package com.thawanlc.consumer_github.service;

import java.util.List;

import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;

import com.thawanlc.consumer_github.dto.RepositoryResponse;

public interface GithubService {
    

    @GetExchange("/user/repos")
    public List<RepositoryResponse> listRepositories(@RequestHeader("Authorization") String token, 
    @RequestHeader("X-GitHub-Api-Version") String apiVersion, @RequestParam("visibility") String visibility);

}
