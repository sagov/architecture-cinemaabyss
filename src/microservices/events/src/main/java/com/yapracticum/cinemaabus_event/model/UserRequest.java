package com.yapracticum.cinemaabus_event.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class UserRequest implements Serializable {
    @JsonProperty("user_id")
    private Long userId;
    private String username;
    private String action;
    private LocalDateTime timestamp;
}
