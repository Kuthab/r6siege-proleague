package com.r6siege.proleaguepredictor.controller;

import com.r6siege.proleaguepredictor.service.R6DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PlayerController {

    @Autowired
    private R6DataService r6DataService;

    @GetMapping("/test/{username}")
    public String testGetPlayer(@PathVariable String username) {
        return r6DataService.getPlayerStats(username, "uplay");
    }
}

