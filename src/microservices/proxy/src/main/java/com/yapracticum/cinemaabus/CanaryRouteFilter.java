package com.yapracticum.cinemaabus;

import lombok.Getter;
import lombok.Setter;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.security.SecureRandom;
import java.util.List;


@Component
public class CanaryRouteFilter extends AbstractGatewayFilterFactory<CanaryRouteFilter.Config> {

    private final SecureRandom random = new SecureRandom();

    public CanaryRouteFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            // Проверяем включена ли канареечная маршрутизация
            if (!config.isEnabled()) {
                // Если выключена - используем основной сервис
                ServerHttpRequest request = exchange.getRequest()
                        .mutate()
                        .uri(config.getPrimary().getUri())
                        .build();
                return chain.filter(exchange.mutate().request(request).build());
            }

            // Проверяем заголовки или куки для принудительного выбора версии
            String forcedVersion = getForcedVersion(exchange.getRequest(), config);
            if (forcedVersion != null) {
                ServerHttpRequest request = exchange.getRequest()
                        .mutate()
                        .uri(getUriForVersion(forcedVersion, config))
                        .build();
                return chain.filter(exchange.mutate().request(request).build());
            }

            // Распределяем трафик по весам
            int randomValue = random.nextInt(100);
            String targetUri;

            if (randomValue < config.getCanary().getWeight()) {
                targetUri = config.getCanary().getUri().toString();
            } else {
                targetUri = config.getPrimary().getUri().toString();
            }

            ServerHttpRequest request = exchange.getRequest()
                    .mutate()
                    .uri(java.net.URI.create(targetUri))
                    .build();

            return chain.filter(exchange.mutate().request(request).build());
        };
    }

    private String getForcedVersion(ServerHttpRequest request, Config config) {
        // Проверяем заголовок
        if (StringUtils.hasText(config.getHeaderName())) {
            String headerValue = request.getHeaders().getFirst(config.getHeaderName());
            if ("canary".equalsIgnoreCase(headerValue)) {
                return "canary";
            } else if ("primary".equalsIgnoreCase(headerValue)) {
                return "primary";
            }
        }

        // Проверяем куки
        if (StringUtils.hasText(config.getCookieName()) && request.getCookies().containsKey(config.getCookieName())) {
            String cookieValue = request.getCookies().getFirst(config.getCookieName()).getValue();
            if ("canary".equalsIgnoreCase(cookieValue)) {
                return "canary";
            } else if ("primary".equalsIgnoreCase(cookieValue)) {
                return "primary";
            }
        }

        return null;
    }

    private java.net.URI getUriForVersion(String version, Config config) {
        if ("canary".equalsIgnoreCase(version)) {
            return config.getCanary().getUri();
        } else {
            return config.getPrimary().getUri();
        }
    }

    @Getter
    @Setter
    public static class Config {
        // Getters and Setters
        private boolean enabled = false;
        private ServiceConfig primary;
        private ServiceConfig canary;
        private String headerName;
        private String cookieName;

    }

    @Setter
    @Getter
    public static class ServiceConfig {
        // Getters and Setters
        private java.net.URI uri;
        private int weight;

    }

    @Override
    public List<String> shortcutFieldOrder() {
        return List.of(
                "enabled",
                "primary",
                "canary",
                "headerName",
                "cookieName"
        );
    }
}
