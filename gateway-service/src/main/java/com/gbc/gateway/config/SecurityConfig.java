package com.gbc.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.web.server.SecurityWebFilterChain;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
@EnableWebFluxSecurity
@EnableReactiveMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {

        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)

                .authorizeExchange(exchanges -> exchanges

                        // -------- PUBLIC ENDPOINTS --------
                        .pathMatchers("/actuator/**").permitAll()
                        .pathMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()

                        // -------- STUDENT ROLE --------
                        .pathMatchers(HttpMethod.POST, "/goals/**").hasRole("student")
                        .pathMatchers(HttpMethod.POST, "/events/**").hasRole("student")
                        .pathMatchers(HttpMethod.POST, "/events/*/register").hasRole("student")

                        // -------- STAFF ROLE --------
                        .pathMatchers(HttpMethod.POST, "/resources/**").hasRole("staff")
                        .pathMatchers(HttpMethod.PUT, "/resources/**").hasRole("staff")
                        .pathMatchers(HttpMethod.DELETE, "/resources/**").hasRole("staff")


                        //-------- EVERYTHING ELSE --------
                        .anyExchange().authenticated()
                )

                //  NON-DEPRECATED JWT CONFIG (Spring Boot 3.3+ SAFE)
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> {})
                )

                .build();
    }
    private Collection<GrantedAuthority> extractRealmRoles(Jwt jwt) {
        Object realmAccess = jwt.getClaims().get("realm_access");
        if (!(realmAccess instanceof java.util.Map<?, ?> realmAccessMap)) {
            return List.of();
        }

        Object roles = realmAccessMap.get("roles");
        if (!(roles instanceof List<?> roleList)) {
            return List.of();
        }

        return roleList.stream()
                .filter(String.class::isInstance)
                .map(String.class::cast)
                .map(roleName -> new SimpleGrantedAuthority("ROLE_" + roleName))
                .collect(Collectors.toList());
    }
}