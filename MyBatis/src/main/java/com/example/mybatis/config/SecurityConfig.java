package com.example.mybatis.config;

import java.util.*;
import org.springframework.http.*;
import org.springframework.web.cors.*;
import org.springframework.security.web.*;
import org.springframework.security.config.*;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.bcrypt.*;
import org.springframework.security.crypto.password.*;
import org.springframework.security.config.annotation.web.builders.*;
import org.springframework.security.config.annotation.web.configuration.*;
import org.springframework.security.config.annotation.method.configuration.*;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> {
            csrf.disable();
        });
        http.cors(cors -> {});
        http.authorizeHttpRequests(auth -> {
            auth.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll();
            auth.requestMatchers("/usuarios/**").permitAll();
            auth.requestMatchers(HttpMethod.GET, "/companias/**", "/documentos/**", "/empleados/**", "/universal/**")
                    .hasAnyRole("USER", "ADMIN");
            auth.requestMatchers("/companias/**", "/documentos/**", "/empleados/**", "/envios-num/**", "/universal/**").hasRole("ADMIN");
            auth.requestMatchers("/programar-envio", "/programar-masivo").hasRole("ADMIN");
            auth.anyRequest().authenticated();
        });

        http.httpBasic(Customizer.withDefaults());

        http.webAuthn(webAuth -> {
            webAuth.rpName("Sistema de Nómina");
            webAuth.rpId("192.168.1.72.nip.io");
            webAuth.allowedOrigins("https://192.168.1.72.nip.io:5173");
        });

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of(
                "http://localhost:5173",
                "http://localhost:4200",
                "https://localhost",
                "http://localhost",
                "http://192.168.1.70:5173",
                "https://192.168.1.72.nip.io:5173"
        ));

        configuration.setAllowedMethods(List.of(
                "GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"
        ));

        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}