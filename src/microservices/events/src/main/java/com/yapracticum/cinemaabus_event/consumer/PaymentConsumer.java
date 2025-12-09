package com.yapracticum.cinemaabus_event.consumer;

import com.yapracticum.cinemaabus_event.model.PaymentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
@Slf4j
public class PaymentConsumer {

    @Bean
    public Consumer<Message<PaymentRequest>> paymentConsumerProcess() {
        return message -> {
            PaymentRequest payload = message.getPayload();
            log.info("Payment received: {}", payload);
        };
    }
}
