package com.example.mybatis.controller;

import java.util.Map;
import java.util.List;
import java.util.HexFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.web.webauthn.api.Bytes;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.mybatis.service.PasskeyCredentialRepository;
import org.springframework.security.web.webauthn.api.CredentialRecord;
import org.springframework.security.web.webauthn.api.AuthenticatorTransport;

@RestController
@RequestMapping("/test/passkey")
public class PasskeyTestController {

    @Autowired
    PasskeyCredentialRepository repository;

    @GetMapping("/credential/{credentialId}")
    public ResponseEntity<?> obtenerCredencial(
            @PathVariable String credentialId) {

        Bytes id = Bytes.fromBase64(credentialId);

        CredentialRecord resultado =
                repository.findByCredentialId(id);

        if (resultado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                Map.of(
                        "credentialId",
                        resultado.getCredentialId().toBase64UrlString(),
                        "signatureCount",
                        resultado.getSignatureCount(),
                        "credentialType",
                        resultado.getCredentialType().getValue(),
                        "transports",
                        resultado.getTransports().stream()
                                .map(AuthenticatorTransport::getValue)
                                .toList()
                )
        );
    }

    @GetMapping("/credentials/{webauthnUserId}")
    public ResponseEntity<?> obtenerCredenciales(@PathVariable String webauthnUserId) {
        Bytes userId = new Bytes(
                HexFormat.of().parseHex(webauthnUserId)
        );

        List<CredentialRecord> resultados =
                repository.findByUserId(userId);

        return ResponseEntity.ok(
                resultados.stream()
                        .map(credencial -> Map.of(
                                "credentialId",
                                credencial.getCredentialId()
                                        .toBase64UrlString(),
                                "signatureCount",
                                credencial.getSignatureCount(),
                                "credentialType",
                                credencial.getCredentialType().getValue()
                        ))
                        .toList()
        );
    }
}
