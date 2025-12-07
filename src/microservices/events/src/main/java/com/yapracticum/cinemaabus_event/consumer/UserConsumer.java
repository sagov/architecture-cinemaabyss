package com.yapracticum.cinemaabus_event.consumer;

import com.yapracticum.cinemaabus_event.model.UserRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
@Slf4j
public class UserConsumer {

    @Bean
    public Consumer<Message<UserRequest>> userConsumerProcess() {
        return message -> {
            UserRequest payload = message.getPayload();
            log.info("User received: {}", payload);
        };
    }
}
