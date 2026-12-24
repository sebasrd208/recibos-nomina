package com.example.mybatis.config;

import java.util.Set;
import java.util.List;
import org.springframework.http.HttpMethod;
import com.example.mybatis.service.PassKeyService;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfigurationSource;
import com.example.mybatis.service.PasskeyCredentialRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.webauthn.api.PublicKeyCredentialRpEntity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.webauthn.management.WebAuthnRelyingPartyOperations;
import org.springframework.security.web.webauthn.management.Webauthn4JRelyingPartyOperations;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.web.webauthn.authentication.HttpSessionPublicKeyCredentialRequestOptionsRepository;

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
            auth.requestMatchers(HttpMethod.POST, "/webauthn/authenticate/options-user").permitAll();
            auth.requestMatchers(HttpMethod.GET, "/companias/**", "/documentos/**", "/empleados/**", "/universal/**")
                    .hasAnyRole("USER", "ADMIN");
            auth.requestMatchers("/companias/**", "/documentos/**", "/empleados/**", "/envios-num/**", "/universal/**").hasRole("ADMIN");
            auth.requestMatchers("/programar-envio", "/programar-masivo").hasRole("ADMIN");
            auth.anyRequest().authenticated();
        });

        http.sessionManagement(session -> {
            session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED);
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
                "https://192.168.1.72.nip.io:5173",
                "https://192.168.1.72.nip.io"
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
    public WebAuthnRelyingPartyOperations webAuthnRelyingPartyOperations(
            PassKeyService passKeyService,
            PasskeyCredentialRepository credentialRepository) {

        return new Webauthn4JRelyingPartyOperations(
                passKeyService,
                credentialRepository,
                PublicKeyCredentialRpEntity.builder()
                        .id("192.168.1.72.nip.io")
                        .name("Sistema de Nómina")
                        .build(),
                Set.of("https://192.168.1.72.nip.io:5173")
        );
    }

    @Bean
    public HttpSessionPublicKeyCredentialRequestOptionsRepository publicKeyCredentialRequestOptionsRepository() {
        return new HttpSessionPublicKeyCredentialRequestOptionsRepository();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}