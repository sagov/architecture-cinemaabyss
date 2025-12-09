package com.yapracticum.cinemaabus_event.controller;

import com.yapracticum.cinemaabus_event.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/events", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class EventsController {

    private final StreamBridge streamBridge;

    @GetMapping("/health")
    public StatusResponse health() {
        return new StatusResponse(Boolean.TRUE);
    }

    @PostMapping("/movie")
    @ResponseStatus(HttpStatus.CREATED)
    public SuccessResponse movie(
            @RequestBody MovieRequest request
    ) {
        Message<MovieRequest> message = MessageBuilder.withPayload(request)
                .build();
        streamBridge.send("movie", message);
        return new SuccessResponse();

    }

    @PostMapping("/user")
    @ResponseStatus(HttpStatus.CREATED)
    public SuccessResponse user(
            @RequestBody UserRequest request
    ) {
        Message<UserRequest> message = MessageBuilder.withPayload(request)
                .build();
        streamBridge.send("user", message);
        return new SuccessResponse();
    }

    @PostMapping("/payment")
    @ResponseStatus(HttpStatus.CREATED)
    public SuccessResponse payment(
            @RequestBody PaymentRequest request
    ) {
        Message<PaymentRequest> message = MessageBuilder.withPayload(request)
                .build();
        streamBridge.send("payment", message);
        return new SuccessResponse();
    }
}
