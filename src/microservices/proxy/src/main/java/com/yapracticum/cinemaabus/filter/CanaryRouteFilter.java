package com.yapracticum.cinemaabus.filter;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.OrderedGatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.security.SecureRandom;

import static org.springframework.cloud.gateway.support.ServerWebExchangeUtils.GATEWAY_REQUEST_URL_ATTR;


@Component
@Slf4j
public class CanaryRouteFilter extends AbstractGatewayFilterFactory<CanaryRouteFilter.Config> {

    private final SecureRandom random = new SecureRandom();

    public CanaryRouteFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return new OrderedGatewayFilter((exchange, chain) -> {
            // Проверяем включена ли канареечная маршрутизация
            if (!config.isEnabled()) {
                return chain.filter(exchange);
            }

            // Распределяем трафик по весам
            int randomValue = random.nextInt(100);
            if (randomValue < config.getWeight()) {
                String targetUri;
                targetUri = config.getUri().toString();
                URI uri = URI.create(targetUri + exchange.getRequest().getPath());
                log.info(uri.toString());
                ServerHttpRequest mutatedRequest = exchange.getRequest().mutate().uri(uri).build();
                exchange.getAttributes().put(GATEWAY_REQUEST_URL_ATTR, mutatedRequest.getURI());
                return chain.filter(exchange.mutate().request(mutatedRequest).build());
            }
            log.info(exchange.getRequest().getURI().toString());
            return chain.filter(exchange);
        }, 15000);
    }


    @Getter
    @Setter
    public static class Config {
        // Getters and Setters
        private boolean enabled = false;
        private URI uri;
        private int weight;
    }
}