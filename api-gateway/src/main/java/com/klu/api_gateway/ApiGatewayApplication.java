
package com.klu.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()

                .route("auth-service", r -> r
                        .path("/auth/**")
                        .uri("lb://AUTH-SERVICE"))
                .route("content-service", r -> r
                        .path("/content/**")
                        .uri("lb://content-service"))

                .route("access-service", r -> r
                        .path("/access/**")
                        .uri("lb://ACCESS-SERVICE"))

                .route("usage-service", r -> r
                        .path("/usage", "/usage/**")
                        .uri("lb://USAGESERVICE"))

                .build();
    }
}
