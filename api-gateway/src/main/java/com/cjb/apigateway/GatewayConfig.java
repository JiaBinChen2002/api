package com.cjb.apigateway;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.OrderedGatewayFilter;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Configuration
public class GatewayConfig {

    // 帮助生成限流的键 key，即根据什么条件来区分不同的请求流
    @Bean
    public KeyResolver userKeyResolver() {
        return exchange -> Mono.just(
                exchange.getRequest().getHeaders().getFirst("X-User-Id")
        );
    }

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder, Bucket bucket) {
        return builder.routes()
                .route("RequestRateLimiter", r -> r.path("/api/**")
                        .filters(f -> f.filter(customRateLimiterFilter(bucket)))
                        .uri("http://localhost:8123"))
                .build();
    }

    @Bean
    public Bucket bucket() {
        return Bucket.builder()
            .addLimit(Bandwidth.classic(10, Refill.intervally(1, Duration.ofSeconds(1))))
            .build();
    }

    @Bean
    public GatewayFilter customRateLimiterFilter(Bucket bucket) {
        return new OrderedGatewayFilter((exchange, chain) -> {
            if (bucket.tryConsume(1)) {
                return chain.filter(exchange);
            }
            exchange.getResponse().setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
            return exchange.getResponse().setComplete();
        }, 0);
    }
}