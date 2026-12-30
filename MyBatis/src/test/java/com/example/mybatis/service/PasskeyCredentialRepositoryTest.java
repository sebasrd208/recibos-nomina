package com.example.mybatis.service;

import java.util.List;
import org.mockito.Mock;
import java.util.HexFormat;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.ArgumentMatchers.anyString;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.springframework.security.web.webauthn.api.Bytes;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.springframework.security.web.webauthn.api.CredentialRecord;

@ExtendWith(MockitoExtension.class)
public class PasskeyCredentialRepositoryTest {

    @Mock
    private PassKeyService passKeyService;

    @InjectMocks
    private PasskeyCredentialRepository repository;

    @Test
    void probarFindByCredentialId_debeRetornarNullSiNoExiste() {

        Bytes credentialId = new Bytes(new byte[]{1, 2, 3});

        when(passKeyService.obtenerCredencial(anyString()))
                .thenReturn(null);

        CredentialRecord resultado =
                repository.findByCredentialId(credentialId);

        assertNull(resultado);

        verify(passKeyService).obtenerCredencial(
                credentialId.toBase64UrlString()
        );
    }

    @Test
    void probarFindByUserId_debeRetornarListaVaciaSiNoExistenCredenciales() {

        String webauthnUserId =
                "6098714F5EEBEFEC0B2C54F481291DC2F9F7EFA0054FD98C7E7C7E0114A24D22";

        Bytes userId = new Bytes(
                HexFormat.of().parseHex(webauthnUserId)
        );

        when(passKeyService.obtenerCredenciales(
                webauthnUserId.toLowerCase()
        )).thenReturn(List.of());

        List<CredentialRecord> resultados =
                repository.findByUserId(userId);

        assertNotNull(resultados);
        assertTrue(resultados.isEmpty());

        verify(passKeyService).obtenerCredenciales(
                webauthnUserId.toLowerCase()
        );
    }
}

