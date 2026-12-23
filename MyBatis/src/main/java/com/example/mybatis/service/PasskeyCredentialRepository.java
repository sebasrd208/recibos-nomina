package com.example.mybatis.service;

import java.util.Set;
import java.util.List;
import java.util.Arrays;
import java.time.Instant;
import java.util.HexFormat;
import java.util.stream.Collectors;

import com.example.mybatis.dto.PasskeySignCountDTO;
import org.springframework.stereotype.Repository;
import com.example.mybatis.dto.PasskeyEliminarDTO;
import com.example.mybatis.dto.PasskeyCredencialDTO;
import org.springframework.security.web.webauthn.api.Bytes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.webauthn.api.CredentialRecord;
import org.springframework.security.web.webauthn.api.AuthenticatorTransport;
import org.springframework.security.web.webauthn.api.ImmutablePublicKeyCose;
import org.springframework.security.web.webauthn.api.PublicKeyCredentialType;
import org.springframework.security.web.webauthn.api.ImmutableCredentialRecord;
import org.springframework.security.web.webauthn.management.UserCredentialRepository;

@Repository
public class PasskeyCredentialRepository implements UserCredentialRepository {

    @Autowired
    PassKeyService passKeyService;

    @Override
    public CredentialRecord findByCredentialId(Bytes credentialId) {

        String id = credentialId.toBase64UrlString();

        PasskeyCredencialDTO dto = passKeyService.obtenerCredencial(id);

        if (dto == null) {
            return null;
        }

        return convertirARecord(dto);
    }

    @Override
    public List<CredentialRecord> findByUserId(Bytes userId) {

        String webauthnUserId =
                HexFormat.of().formatHex(userId.getBytes());

        List<PasskeyCredencialDTO> credenciales =
                passKeyService.obtenerCredenciales(webauthnUserId);

        if (credenciales == null || credenciales.isEmpty()) {
            return List.of();
        }

        return credenciales.stream()
                .map(this::convertirARecord)
                .collect(Collectors.toList());
    }

    @Override
    public void save(CredentialRecord credentialRecord) {

        String credentialId =
                credentialRecord.getCredentialId().toBase64UrlString();

        PasskeyCredencialDTO existente =
                passKeyService.obtenerCredencial(credentialId);

        if (existente != null) {

            PasskeySignCountDTO signCountDTO = new PasskeySignCountDTO();

            signCountDTO.setCredentialId(credentialId);
            signCountDTO.setSignatureCount(
                    String.valueOf(credentialRecord.getSignatureCount())
            );

            passKeyService.actualizarSignCount(signCountDTO);

            return;
        }

        PasskeyCredencialDTO dto = new PasskeyCredencialDTO();

        dto.setCredentialId(
                credentialRecord.getCredentialId().toBase64UrlString()
        );

        dto.setWebauthnUserId(
                HexFormat.of().formatHex(
                        credentialRecord.getUserEntityUserId().getBytes()
                )
        );

        dto.setPublicKey(
                convertirAString(credentialRecord.getPublicKey().getBytes())
        );

        dto.setSignatureCount(
                String.valueOf(credentialRecord.getSignatureCount())
        );

        dto.setCredentialType(
                credentialRecord.getCredentialType().getValue()
        );

        dto.setTransports(
                credentialRecord.getTransports().stream()
                        .map(AuthenticatorTransport::getValue)
                        .collect(Collectors.joining(","))
        );

        dto.setBackupEligible(
                credentialRecord.isBackupEligible() ? "1" : "0"
        );

        dto.setBackupState(
                credentialRecord.isBackupState() ? "1" : "0"
        );

        dto.setUvInitialized(
                credentialRecord.isUvInitialized() ? "1" : "0"
        );

        dto.setLabel(credentialRecord.getLabel());

        dto.setAttestationObject(
                credentialRecord.getAttestationObject() == null
                        ? null
                        : convertirAString(
                        credentialRecord.getAttestationObject().getBytes()
                )
        );

        dto.setAttestationClientData(
                credentialRecord.getAttestationClientDataJSON() == null
                        ? null
                        : convertirAString(
                        credentialRecord.getAttestationClientDataJSON().getBytes()
                )
        );

        passKeyService.registrarCredencial(dto);
    }

    //----------------------------------- ELIMINAR ----------------------------------------------------

    @Override
    public void delete(Bytes credentialId) {

        PasskeyEliminarDTO dto = new PasskeyEliminarDTO();

        dto.setCredentialId(credentialId.toBase64UrlString());

        passKeyService.eliminarCredencial(dto);
    }

    //----------------------------------- CONVERSIONES ------------------------------------------------

    private CredentialRecord convertirARecord(PasskeyCredencialDTO dto) {

        Set<AuthenticatorTransport> transports =
                dto.getTransports() == null || dto.getTransports().isBlank()
                        ? Set.of()
                        : Arrays.stream(dto.getTransports().split(","))
                        .map(String::trim)
                        .filter(valor -> !valor.isEmpty())
                        .map(AuthenticatorTransport::valueOf)
                        .collect(Collectors.toSet());

        Instant fechaTemporal = Instant.EPOCH;

        return ImmutableCredentialRecord.builder()
                .credentialId(Bytes.fromBase64(dto.getCredentialId()))
                .userEntityUserId(
                        new Bytes(
                                HexFormat.of().parseHex(dto.getWebauthnUserId())
                        )
                )
                .publicKey(
                        new ImmutablePublicKeyCose(
                                convertirABytes(dto.getPublicKey())
                        )
                )
                .signatureCount(Long.parseLong(dto.getSignatureCount()))
                .credentialType(
                        PublicKeyCredentialType.valueOf(dto.getCredentialType())
                )
                .transports(transports)
                .backupEligible("1".equals(dto.getBackupEligible()))
                .backupState("1".equals(dto.getBackupState()))
                .uvInitialized("1".equals(dto.getUvInitialized()))
                .label(dto.getLabel())
                .attestationObject(
                        dto.getAttestationObject() == null
                                ? null
                                : new Bytes(convertirABytes(dto.getAttestationObject()))
                )
                .attestationClientDataJSON(
                        dto.getAttestationClientData() == null
                                ? null
                                : new Bytes(convertirABytes(dto.getAttestationClientData()))
                )
                .created(fechaTemporal)
                .lastUsed(fechaTemporal)
                .build();
    }

    private byte[] convertirABytes(String valor) {
        return HexFormat.of().parseHex(valor);
    }

    private String convertirAString(byte[] valor) {
        return HexFormat.of().formatHex(valor);
    }
}
