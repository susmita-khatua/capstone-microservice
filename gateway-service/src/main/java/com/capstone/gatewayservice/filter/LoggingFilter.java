package com.capstone.gatewayservice.filter;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

import org.springframework.cloud.gateway.filter.*;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

@Component
@Slf4j
public class LoggingFilter implements GlobalFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        log.info("Incoming request: {}", exchange.getRequest().getURI());
        long start = System.currentTimeMillis();

        return chain.filter(exchange)
                .doFinally(signal -> {
                    long time = System.currentTimeMillis() - start;
                    log.info("Completed in {} ms", time);
                });
    }
}
