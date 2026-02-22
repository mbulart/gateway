package com.gateway.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

/**
 * Configuration de sécurité réactive pour le Gateway.
 * - JWT obligatoire pour toutes les routes sauf celles définies en permitAll
 * - Routes publiques : /i/**, /webhooks/payments/**, /api/v1/auth/**, /actuator/health/**
 * - Resource Server OAuth2 avec validation JWT via issuer-uri
 * - CSRF désactivé (API stateless, approprié pour Gateway)
 */
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchanges -> exchanges
                        // Invitations publiques - accès direct sans auth
                        .pathMatchers("/i/**").permitAll()
                        // Webhooks paiement - appelés par le provider (Stripe, etc.)
                        .pathMatchers("/webhooks/payments/**").permitAll()
                        // Auth - login, register, refresh token
                        .pathMatchers("/api/v1/auth/**").permitAll()
                        // Actuator health - pour load balancer et monitoring
                        .pathMatchers("/actuator/health/**").permitAll()
                        // Toutes les autres routes nécessitent un JWT valide
                        .anyExchange().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> {
                            // La validation JWT est configurée via spring.security.oauth2.resourceserver.jwt.issuer-uri
                        })
                )
                .build();
    }
}
