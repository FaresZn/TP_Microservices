package com.sesame.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Routes explicites (routage dynamique via Eureka grâce à lb://).
 *   GET /api/students/student/1  -> StripPrefix=2 -> /student/1    sur ms-student-service
 *   GET /api/reservations        -> StripPrefix=1 -> /reservations sur ms-reservation-service
 * Elles coexistent avec le Discovery Locator activé dans application.properties.
 */
@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()

                // Route 1 : Student Service
                .route("student-route", r -> r
                        .path("/api/students/**")          // Predicate
                        .filters(f -> f.stripPrefix(2))   // Filter : retire /api/students
                        .uri("lb://ms-student-service"))  // Destination via Eureka + load balancing

                // Route 2 : Reservation Service
                .route("reservation-route", r -> r
                        .path("/api/reservations/**")
                        .filters(f -> f.stripPrefix(1))   // retire /api
                        .uri("lb://ms-reservation-service"))

                .build();
    }
}
