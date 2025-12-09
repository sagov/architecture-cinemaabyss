package com.yapracticum.cinemaabus.controller;

import com.yapracticum.cinemaabus.model.StatusResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/proxy", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class HealthController {

    @GetMapping("/health")
    public StatusResponse health() {
        return new StatusResponse(Boolean.TRUE);
    }
}
