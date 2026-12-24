package com.example.mybatis.controller;

import java.util.Map;
import java.util.List;
import org.springframework.http.ResponseEntity;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.example.mybatis.service.PassKeyService;
import com.example.mybatis.dto.PasskeyAuthenticationDTO;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.webauthn.api.PublicKeyCredentialRequestOptions;
import org.springframework.security.web.webauthn.management.WebAuthnRelyingPartyOperations;
import org.springframework.security.web.webauthn.management.ImmutablePublicKeyCredentialRequestOptionsRequest;
import org.springframework.security.web.webauthn.authentication.HttpSessionPublicKeyCredentialRequestOptionsRepository;

@RestController
public class PasskeyAuthenticationController {

    @Autowired
    private PassKeyService passKeyService;

    @Autowired
    private WebAuthnRelyingPartyOperations relyingPartyOperations;

    @Autowired
    private HttpSessionPublicKeyCredentialRequestOptionsRepository optionsRepository;

    @PostMapping("/webauthn/authenticate/options-user")
    public ResponseEntity<?> obtenerOpcionesAutenticacion(
            @RequestBody PasskeyAuthenticationDTO request,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse) {

        String username = request.getUsername();

        if (username == null || username.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "El username es obligatorio"));
        }

        if (!passKeyService.tienePasskey(username)) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "El usuario no tiene una Passkey registrada"));
        }

        Authentication authentication =
                UsernamePasswordAuthenticationToken.authenticated(
                        username,
                        null,
                        List.of()
                );

        PublicKeyCredentialRequestOptions options =
                relyingPartyOperations.createCredentialRequestOptions(
                        new ImmutablePublicKeyCredentialRequestOptionsRequest(
                                authentication
                        )
                );

        optionsRepository.save(httpRequest, httpResponse, options);

        return ResponseEntity.ok(options);
    }
}
