package com.sdiig.gateway;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
// Duration import removed — not needed after backoff removal
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

/**
 * API Gateway Configuration with Spring Cloud Gateway
 * Routes traffic to microservices and adds resilience patterns
 */
@Configuration
public class GatewayConfig {

    private static final Logger logger = LoggerFactory.getLogger(GatewayConfig.class);

    /**
     * Configure routes for microservices
     */
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Product Service Route
                .route("product-service", r -> r
                        .path("/api/products/**")
                        .filters(f -> f
                                .retry(config -> config
                                        .setRetries(2)
                                        .setMethods(HttpMethod.GET, HttpMethod.POST, HttpMethod.PUT, HttpMethod.DELETE))
                                .circuitBreaker(config -> config
                                        .setName("productServiceCircuitBreaker")
                                        .setFallbackUri("forward:/fallback/product"))
                                .addRequestHeader("X-Gateway-Time", System.currentTimeMillis() + "")
                                .addResponseHeader("X-Gateway", "sdiig-gateway"))
                        .uri("lb://PRODUCT-SERVICE"))  // Load balanced via Eureka

                // User Service Route
                .route("user-service", r -> r
                        .path("/api/users/**")
                        .filters(f -> f
                                .retry(config -> config
                                        .setRetries(2)
                                        .setMethods(HttpMethod.GET, HttpMethod.POST, HttpMethod.PUT, HttpMethod.DELETE))
                                .circuitBreaker(config -> config
                                        .setName("userServiceCircuitBreaker")
                                        .setFallbackUri("forward:/fallback/user"))
                                .addRequestHeader("X-Gateway-Time", System.currentTimeMillis() + "")
                                .addResponseHeader("X-Gateway", "sdiig-gateway"))
                        .uri("lb://USER-SERVICE"))

                // Health check endpoint
                .route("eureka-health", r -> r
                        .path("/health/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("http://eureka:8761"))

                .build();
    }

        // Circuit breaker event consumer removed to avoid compatibility issues
}
