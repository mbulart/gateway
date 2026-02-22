package com.gateway.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Propriétés de configuration des URLs des microservices.
 * Récupère les valeurs depuis application.properties (services.identity.url, etc.)
 * Note: Nom différent de "GatewayProperties" pour éviter conflit avec Spring Cloud Gateway.
 */
@Component
@ConfigurationProperties(prefix = "services")
public class MicroservicesProperties {

    private String identityServiceUrl;
    private String eventServiceUrl;
    private String guestServiceUrl;
    private String mediaServiceUrl;
    private String paymentServiceUrl;
    private String notificationServiceUrl;

    public String getIdentityServiceUrl() {
        return identityServiceUrl;
    }

    public void setIdentityServiceUrl(String identityServiceUrl) {
        this.identityServiceUrl = identityServiceUrl;
    }

    public String getEventServiceUrl() {
        return eventServiceUrl;
    }

    public void setEventServiceUrl(String eventServiceUrl) {
        this.eventServiceUrl = eventServiceUrl;
    }

    public String getGuestServiceUrl() {
        return guestServiceUrl;
    }

    public void setGuestServiceUrl(String guestServiceUrl) {
        this.guestServiceUrl = guestServiceUrl;
    }

    public String getMediaServiceUrl() {
        return mediaServiceUrl;
    }

    public void setMediaServiceUrl(String mediaServiceUrl) {
        this.mediaServiceUrl = mediaServiceUrl;
    }

    public String getPaymentServiceUrl() {
        return paymentServiceUrl;
    }

    public void setPaymentServiceUrl(String paymentServiceUrl) {
        this.paymentServiceUrl = paymentServiceUrl;
    }

    public String getNotificationServiceUrl() {
        return notificationServiceUrl;
    }

    public void setNotificationServiceUrl(String notificationServiceUrl) {
        this.notificationServiceUrl = notificationServiceUrl;
    }
}
