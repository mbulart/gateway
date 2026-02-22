package com.gateway.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration des routes du Gateway.
 * Définit le routage vers chaque microservice en fonction du path de la requête.
 * Chaque route utilise un path predicate et forward le trafic vers l'URL du service cible.
 */
@Configuration
public class GatewayRoutesConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder,
                                          MicroservicesProperties microservicesProperties) {
        return builder.routes()
                // Identity / Auth - authentification et gestion utilisateurs
                .route("identity-service", r -> r
                        .path("/api/v1/auth/**")
                        .uri(microservicesProperties.getIdentityServiceUrl()))
                // Event - gestion des événements (mariage, etc.)
                .route("event-service", r -> r
                        .path("/api/v1/events/**")
                        .uri(microservicesProperties.getEventServiceUrl()))
                // Guest - gestion des invités
                .route("guest-service-api", r -> r
                        .path("/api/v1/guests/**")
                        .uri(microservicesProperties.getGuestServiceUrl()))
                // Invitations publiques (accès direct aux invitations sans auth)
                .route("guest-service-invitations", r -> r
                        .path("/i/**")
                        .uri(microservicesProperties.getGuestServiceUrl()))
                // Media - stockage et gestion des médias
                .route("media-service", r -> r
                        .path("/api/v1/media/**")
                        .uri(microservicesProperties.getMediaServiceUrl()))
                // Payment - paiements et webhooks
                .route("payment-service-api", r -> r
                        .path("/api/v1/payments/**")
                        .uri(microservicesProperties.getPaymentServiceUrl()))
                .route("payment-service-webhooks", r -> r
                        .path("/webhooks/payments/**")
                        .uri(microservicesProperties.getPaymentServiceUrl()))
                // Notification - envoi de notifications
                .route("notification-service", r -> r
                        .path("/api/v1/notifications/**")
                        .uri(microservicesProperties.getNotificationServiceUrl()))
                .build();
    }
}
