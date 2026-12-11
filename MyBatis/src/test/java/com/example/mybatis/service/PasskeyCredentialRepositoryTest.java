package com.example.mybatis.service;

import java.util.List;
import java.util.HexFormat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.security.web.webauthn.api.Bytes;
import org.springframework.security.web.webauthn.api.CredentialRecord;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class PasskeyCredentialRepositoryTest {

    @Autowired
    PasskeyCredentialRepository repository;

    @Test
    void probarFindByCredentialId() {

        String credentialId = "AQUI_TU_CREDENTIAL_ID";

        Bytes id = Bytes.fromBase64(credentialId);

        CredentialRecord resultado =
                repository.findByCredentialId(id);

        assertNotNull(resultado);

        System.out.println("Credencial recuperada:");
        System.out.println("ID: " +
                resultado.getCredentialId().toBase64UrlString());
        System.out.println("Tipo: " +
                resultado.getCredentialType().getValue());
        System.out.println("Sign count: " +
                resultado.getSignatureCount());
    }

    @Test
    void probarFindByUserId() {

        String webauthnUserId = "6098714F5EEBEFEC0B2C54F481291DC2F9F7EFA0054FD98C7E7C7E0114A24D22";

        Bytes userId = new Bytes(
                HexFormat.of().parseHex(webauthnUserId)
        );

        List<CredentialRecord> resultados =
                repository.findByUserId(userId);

        assertNotNull(resultados);
        assertFalse(resultados.isEmpty());

        System.out.println("Credenciales recuperadas: "
                + resultados.size());

        resultados.forEach(credencial -> {
            System.out.println(
                    "ID: " + credencial.getCredentialId()
                            .toBase64UrlString()
            );
            System.out.println(
                    "Tipo: " +
                            credencial.getCredentialType().getValue()
            );
        });
    }
}

