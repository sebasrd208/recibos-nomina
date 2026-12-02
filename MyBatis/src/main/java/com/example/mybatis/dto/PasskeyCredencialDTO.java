package com.example.mybatis.dto;

import lombok.Data;

@Data
public class PasskeyCredencialDTO {

    private String credentialId;
    private String webauthnUserId;
    private String publicKey;
    private String signatureCount;
    private String credentialType;
    private String transports;
    private String backupEligible;
    private String backupState;
    private String uvInitialized;
    private String label;
    private String attestationObject;
    private String attestationClientData;
}
