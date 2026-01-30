package com.r6siege.proleaguepredictor.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import org.springframework.http.HttpHeaders;

@Service
public class R6DataService {

    @Value("${r6data.api.key}")
    private String apikey;

    @Value("${r6data.base.url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String getPlayerStats(String username, String platform) {
        String url = baseUrl + "/api/stats?type=stats&nameOnPlatform=" + username
                + "&platformType=" + platform + "&platform_families=pc";

        HttpHeaders headers = new HttpHeaders();
        headers.set("api-key", apikey);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                String.class
        );

        return response.getBody();

    }

}
