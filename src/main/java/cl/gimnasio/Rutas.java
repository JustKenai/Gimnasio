package cl.gimnasio;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Rutas {

    @Bean
    public RouteLocator configurarRutas(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("clase-service", r -> r.path("/api/clase/**", "/api/clase")
                        .uri("lb://clase"))

                .route("entrenador-service", r -> r.path("/api/entrenador/**", "/api/entrenador")
                        .uri("lb://entrenador"))

                .route("horario-service", r -> r.path("/api/horario/**", "/api/horario")
                        .uri("lb://horario"))

                .route("notificacion-service", r -> r.path("/api/notificacion/**", "/api/notificacion")
                        .uri("lb://notificacion"))

                .route("planSucripcion-service", r -> r.path("/api/planSuscripcion/**", "/api/planSuscripcion")
                        .uri("lb://planSuscripcion"))

                .route("pago-service", r -> r.path("/api/pago/**", "/api/pago")
                        .uri("lb://pago"))

                .route("socio-service", r -> r.path("/api/socio/**", "/api/socio")
                        .uri("lb://socio"))

                .route("rutina-service", r -> r.path("/api/rutina/**", "/api/rutina")
                        .uri("lb://rutina"))

                .route("registroAcceso-service", r -> r.path("/api/registroAcceso/**", "/api/registroAcceso")
                        .uri("lb://registroAcceso"))

                .route("inventario-service", r -> r.path("/api/inventario/**", "/api/inventario")
                        .uri("lb://inventario"))

                .route("notificacion-auth", r -> r.path("/api/auth/**", "/api/auth")
                        .uri("lb://notificacion"))

                .build();
    }
}