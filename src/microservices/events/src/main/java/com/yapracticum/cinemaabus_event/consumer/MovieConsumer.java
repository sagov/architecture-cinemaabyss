package com.yapracticum.cinemaabus_event.consumer;

import com.yapracticum.cinemaabus_event.model.MovieRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
@Slf4j
public class MovieConsumer {

    @Bean
    public Consumer<Message<MovieRequest>> movieConsumerProcess() {
        return message -> {
            MovieRequest payload = message.getPayload();
            log.info("Movie received: {}", payload);
        };
    }
}
