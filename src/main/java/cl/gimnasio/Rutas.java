package cl.gimnasio;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
import java.util.Arrays;

@Configuration
public class Rutas {

    @Bean
    public RouteLocator configurarRutas(RouteLocatorBuilder builder) {
        return builder.routes()
                // 1. Clase
                .route("clase-service", r -> r.path("/api/clase/**", "/api/clase")
                        .filters(f -> f.stripPrefix(2)
                                .addRequestHeader("X-Forwarded-Prefix", "/api/clase")
                                .preserveHostHeader())
                        .uri("lb://clase"))

                // 2. Entrenador
                .route("entrenador-service", r -> r.path("/api/entrenador/**", "/api/entrenador")
                        .filters(f -> f.stripPrefix(2)
                                .addRequestHeader("X-Forwarded-Prefix", "/api/entrenador")
                                .preserveHostHeader())
                        .uri("lb://entrenador"))

                // 3. Horario
                .route("horario-service", r -> r.path("/api/horario/**", "/api/horario")
                        .filters(f -> f.stripPrefix(2)
                                .addRequestHeader("X-Forwarded-Prefix", "/api/horario")
                                .preserveHostHeader())
                        .uri("lb://horario"))

                // 4. Notificacion
                .route("notificacion-service", r -> r.path("/api/notificacion/**", "/api/notificacion")
                        .filters(f -> f.stripPrefix(2)
                                .addRequestHeader("X-Forwarded-Prefix", "/api/notificacion")
                                .preserveHostHeader())
                        .uri("lb://notificacion"))

                // 5. Plan Suscripcion
                .route("planSucripcion-service", r -> r.path("/api/planSuscripcion/**", "/api/planSuscripcion")
                        .filters(f -> f.stripPrefix(2)
                                .addRequestHeader("X-Forwarded-Prefix", "/api/planSuscripcion")
                                .preserveHostHeader())
                        .uri("lb://planSuscripcion"))

                // 6. Pago
                .route("pago-service", r -> r.path("/api/pago/**", "/api/pago")
                        .filters(f -> f.stripPrefix(2)
                                .addRequestHeader("X-Forwarded-Prefix", "/api/pago")
                                .preserveHostHeader())
                        .uri("lb://pago"))

                // 7. Socio
                .route("socio-service", r -> r.path("/api/socio/**", "/api/socio")
                        .filters(f -> f.stripPrefix(2)
                                .addRequestHeader("X-Forwarded-Prefix", "/api/socio")
                                .preserveHostHeader())
                        .uri("lb://socio"))

                // 8. Rutina
                .route("rutina-service", r -> r.path("/api/rutina/**", "/api/rutina")
                        .filters(f -> f.stripPrefix(2)
                                .addRequestHeader("X-Forwarded-Prefix", "/api/rutina")
                                .preserveHostHeader())
                        .uri("lb://rutina"))

                // 9. Registro Acceso
                .route("registroAcceso-service", r -> r.path("/api/registroAcceso/**", "/api/registroAcceso")
                        .filters(f -> f.stripPrefix(2)
                                .addRequestHeader("X-Forwarded-Prefix", "/api/registroAcceso")
                                .preserveHostHeader())
                        .uri("lb://registroAcceso"))

                // 10. Inventario
                .route("inventario-service", r -> r.path("/api/inventario/**", "/api/inventario")
                        .filters(f -> f.stripPrefix(2)
                                .addRequestHeader("X-Forwarded-Prefix", "/api/inventario")
                                .preserveHostHeader())
                        .uri("lb://inventario"))

                .build();
    }

    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration corsConfig = new CorsConfiguration();
        corsConfig.setAllowedOriginPatterns(Arrays.asList("*"));
        corsConfig.setAllowedMethods(Arrays.asList("*"));
        corsConfig.setAllowedHeaders(Arrays.asList("*"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfig);

        return new CorsWebFilter(source);
    }
}