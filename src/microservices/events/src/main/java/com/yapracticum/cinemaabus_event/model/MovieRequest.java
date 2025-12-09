package com.yapracticum.cinemaabus_event.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class MovieRequest implements Serializable {
    @JsonProperty("movie_id")
    private Long movieId;
    private String title;
    private String action;
    @JsonProperty("user_id")
    private Long userId;
}
