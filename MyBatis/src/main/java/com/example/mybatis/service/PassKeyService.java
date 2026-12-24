package com.example.mybatis.service;

import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.HexFormat;
import org.jspecify.annotations.Nullable;
import com.example.mybatis.dto.PasskeyDTO;
import com.example.mybatis.dto.UsuariosDTO;
import org.springframework.stereotype.Service;
import com.example.mybatis.mappers.MapeoGeneral;
import com.example.mybatis.dto.PasskeyUsuarioDTO;
import com.example.mybatis.dto.PasskeyEliminarDTO;
import org.springframework.dao.DataAccessException;
import com.example.mybatis.dto.PasskeySignCountDTO;
import com.example.mybatis.dto.PasskeyCredencialDTO;
import org.springframework.security.web.webauthn.api.Bytes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.webauthn.api.PublicKeyCredentialUserEntity;
import org.springframework.security.web.webauthn.api.ImmutablePublicKeyCredentialUserEntity;
import org.springframework.security.web.webauthn.management.PublicKeyCredentialUserEntityRepository;

@Service
public class PassKeyService implements PublicKeyCredentialUserEntityRepository {

    @Autowired
    MapeoGeneral mapeo;

    @Autowired
    UsuariosService service;

    public PasskeyUsuarioDTO obtenerUsuario(String username) {
        Map<String, Object> params = new HashMap<>();

        params.put("PA_USERNAME", username);

        mapeo.SP_GET_PASSKEY_USUARIO(params);

        List<PasskeyUsuarioDTO> usuarios =
                (List<PasskeyUsuarioDTO>) params.get("rec_cursor");

        return usuarios == null || usuarios.isEmpty()
                ? null
                : usuarios.get(0);
    }

    public PasskeyUsuarioDTO obtenerUsuarioPorWebauthnId(String webauthnUserId) {
        Map<String, Object> params = new HashMap<>();

        params.put("PA_WEBAUTHN_USER_ID", webauthnUserId);

        mapeo.SP_GET_PASSKEY_USUARIO_ID(params);

        List<PasskeyUsuarioDTO> usuarios =
                (List<PasskeyUsuarioDTO>) params.get("rec_cursor");

        return usuarios == null || usuarios.isEmpty()
                ? null
                : usuarios.get(0);
    }

    public void registrarUsuario(PasskeyUsuarioDTO dto) {
        Map<String, Object> params = new HashMap<>();

        params.put("PA_ID_USUARIO", dto.getIdUsuario());
        params.put("PA_WEBAUTHN_USER_ID", dto.getWebauthnUserId());

        try {
            mapeo.SP_SET_PASSKEY_USUARIO(params);
        } catch (DataAccessException s) {
            throw new RuntimeException(s.getMostSpecificCause().getMessage());
        }
    }

    //-----------------------------------------CREDENCIALES------------------------------------------

    public PasskeyCredencialDTO obtenerCredencial(String credentialId) {
        Map<String, Object> params = new HashMap<>();

        params.put("PA_CREDENTIAL_ID", credentialId);

        mapeo.SP_GET_PASSKEY_CREDENCIAL(params);

        List<PasskeyCredencialDTO> credenciales =
                (List<PasskeyCredencialDTO>) params.get("rec_cursor");

        return credenciales == null || credenciales.isEmpty()
                ? null
                : credenciales.get(0);
    }

    public List<PasskeyCredencialDTO> obtenerCredenciales(String webauthnUserId) {
        Map<String, Object> params = new HashMap<>();

        params.put("PA_WEBAUTHN_USER_ID", webauthnUserId);

        mapeo.SP_GET_PASSKEY_CREDENCIALES(params);

        List<PasskeyCredencialDTO> credenciales =
                (List<PasskeyCredencialDTO>) params.get("rec_cursor");

        return credenciales;
    }

    public void registrarCredencial(PasskeyCredencialDTO dto) {
        Map<String, Object> params = new HashMap<>();

        params.put("PA_CREDENTIAL_ID", dto.getCredentialId());
        params.put("PA_WEBAUTHN_USER_ID", dto.getWebauthnUserId());
        params.put("PA_PUBLIC_KEY", dto.getPublicKey());
        params.put("PA_SIGNATURE_COUNT", dto.getSignatureCount());
        params.put("PA_CREDENTIAL_TYPE", dto.getCredentialType());
        params.put("PA_TRANSPORTS", dto.getTransports());
        params.put("PA_BACKUP_ELIGIBLE", dto.getBackupEligible());
        params.put("PA_BACKUP_STATE", dto.getBackupState());
        params.put("PA_UV_INITIALIZED", dto.getUvInitialized());
        params.put("PA_LABEL", dto.getLabel());
        params.put("PA_ATTESTATION_OBJECT", dto.getAttestationObject());
        params.put("PA_ATTESTATION_CLIENT_DATA", dto.getAttestationClientData());

        try {
            mapeo.SP_SET_PASSKEY_CREDENCIAL(params);
        } catch (DataAccessException s) {
            throw new RuntimeException(s.getMostSpecificCause().getMessage());
        }
    }

    //-----------------------------------------SIGN COUNT-------------------------------------------

    public void actualizarSignCount(PasskeySignCountDTO dto) {
        Map<String, Object> params = new HashMap<>();

        params.put("PA_CREDENTIAL_ID", dto.getCredentialId());
        params.put("PA_SIGNATURE_COUNT", dto.getSignatureCount());

        try {
            mapeo.SP_UPD_PASSKEY_SIGN_COUNT(params);
        } catch (DataAccessException s) {
            throw new RuntimeException(s.getMostSpecificCause().getMessage());
        }
    }

    //-----------------------------------------ELIMINAR---------------------------------------------

    public void eliminarCredencial(PasskeyEliminarDTO dto) {
        Map<String, Object> params = new HashMap<>();

        params.put("PA_CREDENTIAL_ID", dto.getCredentialId());

        try {
            mapeo.SP_DEL_PASSKEY_CREDENCIAL(params);
        } catch (DataAccessException s) {
            throw new RuntimeException(s.getMostSpecificCause().getMessage());
        }
    }

    public void eliminarUsuario(PasskeyEliminarDTO dto) {
        Map<String, Object> params = new HashMap<>();

        params.put("PA_ID_USUARIO", dto.getIdUsuario());

        try {
            mapeo.SP_DEL_PASSKEY_USUARIO(params);
        } catch (DataAccessException s) {
            throw new RuntimeException(s.getMostSpecificCause().getMessage());
        }
    }

    @Override
    public @Nullable PublicKeyCredentialUserEntity findById(Bytes id) {
        String webauthnUserId = HexFormat.of().formatHex(id.getBytes());

        PasskeyUsuarioDTO usuario = obtenerUsuarioPorWebauthnId(webauthnUserId);

        if (usuario == null) {
            return null;
        }

        return ImmutablePublicKeyCredentialUserEntity.builder()
                .id(id)
                .name(usuario.getUsername())
                .displayName(usuario.getDisplayName())
                .build();
    }

    @Override
    public @Nullable PublicKeyCredentialUserEntity findByUsername(String username) {
        PasskeyUsuarioDTO usuario = obtenerUsuario(username);

        if (usuario == null) {
            return null;
        }

        return ImmutablePublicKeyCredentialUserEntity.builder()
                .id(new Bytes(HexFormat.of().parseHex(usuario.getWebauthnUserId())))
                .name(usuario.getUsername())
                .displayName(usuario.getDisplayName())
                .build();
    }

    @Override
    public void save(PublicKeyCredentialUserEntity userEntity) {
        UsuariosDTO usuario = service.obtenerUsuario(userEntity.getName());

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }

        PasskeyUsuarioDTO dto = new PasskeyUsuarioDTO();

        dto.setIdUsuario(String.valueOf(usuario.getIdUsuario()));
        dto.setWebauthnUserId(
                HexFormat.of().formatHex(userEntity.getId().getBytes())
        );
        dto.setUsername(userEntity.getName());
        dto.setDisplayName(userEntity.getDisplayName());

        registrarUsuario(dto);
    }

    @Override
    public void delete(Bytes id) {
        String webauthnUserId = HexFormat.of().formatHex(id.getBytes());

        PasskeyUsuarioDTO usuario = obtenerUsuarioPorWebauthnId(webauthnUserId);

        if (usuario == null) {
            return;
        }

        PasskeyEliminarDTO dto = new PasskeyEliminarDTO();

        dto.setIdUsuario(usuario.getIdUsuario());

        eliminarUsuario(dto);
    }

    public boolean tienePasskey(String username) {
        PasskeyUsuarioDTO usuario = obtenerUsuario(username);

        if (usuario == null) {
            return false;
        }

        List<PasskeyCredencialDTO> credenciales =
                obtenerCredenciales(usuario.getWebauthnUserId());

        return credenciales != null && !credenciales.isEmpty();
    }

    public PasskeyDTO obtenerPasskey(String username){
        Map<String, Object> params = new HashMap<>();
        params.put("PA_USERNAME", username);
        mapeo.SP_GET_PASSKEY_ESTADO(params);

        List<PasskeyDTO> passkeys = (List<PasskeyDTO>) params.get("rec_cursor");

        return passkeys.get(0);
    }

    public void actualizarPasskey(PasskeyDTO dto) {
        Map<String, Object> params = new HashMap<>();

        params.put("PA_USERNAME", dto.getUsername());
        String passkeyEnabled;

        if (Boolean.parseBoolean(dto.getPasskeyEnabled())) {
            passkeyEnabled = "1";
        } else {
            passkeyEnabled = "0";
        }

        params.put("PA_PASSKEY_ENABLED", passkeyEnabled);

        mapeo.SP_UPD_PASSKEY_ENABLED(params);
    }

}
