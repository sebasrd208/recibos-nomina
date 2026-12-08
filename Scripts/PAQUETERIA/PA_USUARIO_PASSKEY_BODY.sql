CREATE OR REPLACE PACKAGE BODY PA_USUARIO_PASSKEY AS

    PROCEDURE SP_SET_PASSKEY_USUARIO(
        PA_ID_USUARIO IN NVARCHAR2,
        PA_WEBAUTHN_USER_ID IN NVARCHAR2
    ) AS
        v_id_usuario NUMBER;
        v_webauthn_user_id RAW(32);
        v_username NVARCHAR2(100);
        v_display_name NVARCHAR2(200);
    BEGIN
        IF TRIM(PA_ID_USUARIO) IS NULL
           OR TRIM(PA_WEBAUTHN_USER_ID) IS NULL THEN

            RAISE_APPLICATION_ERROR(-20000,'NO SE PERMITEN VALORES VACIOS');
        ELSIF NOT REGEXP_LIKE(PA_ID_USUARIO, '^[0-9]+$') THEN
            RAISE_APPLICATION_ERROR(-20001, 'EL ID DE USUARIO TIENE QUE SER NUMERICO');

        ELSIF NOT REGEXP_LIKE(PA_WEBAUTHN_USER_ID, '^[A-Fa-f0-9]{64}$') THEN
            RAISE_APPLICATION_ERROR(-20001,'EL WEBAUTHN_USER_ID DEBE CONTENER 64 CARACTERES HEXADECIMALES');

        ELSE
            v_id_usuario := TO_NUMBER(PA_ID_USUARIO);
            v_webauthn_user_id := HEXTORAW(PA_WEBAUTHN_USER_ID);

            SELECT USUARIO, NOMBRE_COMPLETO
            INTO v_username, v_display_name
            FROM TA_USUARIOS
            WHERE ID_USUARIO = v_id_usuario;

            INSERT INTO TA_PASSKEY_USUARIOS (
                ID_USUARIO,
                WEBAUTHN_USER_ID,
                USERNAME,
                DISPLAY_NAME
            )
            VALUES (
                v_id_usuario,
                v_webauthn_user_id,
                v_username,
                v_display_name
            );

            DBMS_OUTPUT.PUT_LINE(
                'IDENTIDAD PASSKEY REGISTRADA EXITOSAMENTE'
            );
        END IF;

    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RAISE_APPLICATION_ERROR(-20002,'EL USUARIO DEL SISTEMA NO EXISTE');

        WHEN DUP_VAL_ON_INDEX THEN
            RAISE_APPLICATION_ERROR(-20003, 'EL USUARIO YA TIENE UNA IDENTIDAD PASSKEY O EL IDENTIFICADOR YA EXISTE');

        WHEN OTHERS THEN
            IF SQLCODE BETWEEN -20999 AND -20000 THEN
                RAISE;
            ELSE
                RAISE_APPLICATION_ERROR(-20099, 'ERROR EN SP_SET_PASSKEY_USUARIO: ' || SQLERRM);
            END IF;
    END SP_SET_PASSKEY_USUARIO;

    PROCEDURE SP_GET_PASSKEY_USUARIO(
        PA_USERNAME IN NVARCHAR2,
        REC_CURSOR OUT SYS_REFCURSOR
    ) AS
        v_dummy NUMBER;
    BEGIN
        IF TRIM(PA_USERNAME) IS NULL THEN
            RAISE_APPLICATION_ERROR(-20000, 'NO SE PERMITEN VALORES VACIOS');
        ELSE
            SELECT 1
            INTO v_dummy
            FROM TA_PASSKEY_USUARIOS
            WHERE UPPER(USERNAME) = UPPER(PA_USERNAME)
              AND ROWNUM = 1;

            OPEN REC_CURSOR FOR
                SELECT
                    ID_PASSKEY_USUARIO,
                    ID_USUARIO,
                    WEBAUTHN_USER_ID,
                    USERNAME,
                    DISPLAY_NAME,
                    FECHA_REGISTRO
                FROM TA_PASSKEY_USUARIOS
                WHERE UPPER(USERNAME) = UPPER(PA_USERNAME);
        END IF;

    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RAISE_APPLICATION_ERROR(-20002, 'EL USUARIO NO TIENE PASSKEY REGISTRADA');

        WHEN OTHERS THEN
            IF SQLCODE BETWEEN -20999 AND -20000 THEN
                RAISE;
            ELSE
                RAISE_APPLICATION_ERROR(-20099, 'ERROR EN SP_GET_PASSKEY_USUARIO: ' || SQLERRM);
            END IF;
    END SP_GET_PASSKEY_USUARIO;

    PROCEDURE SP_GET_PASSKEY_USUARIO_ID(
        PA_WEBAUTHN_USER_ID IN NVARCHAR2,
        REC_CURSOR OUT SYS_REFCURSOR
    ) AS
        v_webauthn_user_id RAW(32);
        v_dummy NUMBER;
    BEGIN
        IF TRIM(PA_WEBAUTHN_USER_ID) IS NULL THEN
            RAISE_APPLICATION_ERROR(-20000, 'NO SE PERMITEN VALORES VACIOS');

        ELSIF NOT REGEXP_LIKE(PA_WEBAUTHN_USER_ID, '^[A-Fa-f0-9]{64}$') THEN
            RAISE_APPLICATION_ERROR(
                -20001,
                'EL WEBAUTHN_USER_ID NO TIENE UN FORMATO VALIDO'
            );
        ELSE
            v_webauthn_user_id := HEXTORAW(PA_WEBAUTHN_USER_ID);

            SELECT 1
            INTO v_dummy
            FROM TA_PASSKEY_USUARIOS
            WHERE WEBAUTHN_USER_ID = v_webauthn_user_id;

            OPEN REC_CURSOR FOR
                SELECT
                    ID_PASSKEY_USUARIO,
                    ID_USUARIO,
                    WEBAUTHN_USER_ID,
                    USERNAME,
                    DISPLAY_NAME,
                    FECHA_REGISTRO
                FROM TA_PASSKEY_USUARIOS
                WHERE WEBAUTHN_USER_ID = v_webauthn_user_id;
        END IF;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RAISE_APPLICATION_ERROR(-20002,'NO EXISTE LA IDENTIDAD PASSKEY');

        WHEN OTHERS THEN
            IF SQLCODE BETWEEN -20999 AND -20000 THEN
                RAISE;
            ELSE
                RAISE_APPLICATION_ERROR(-20099, 'ERROR EN SP_GET_PASSKEY_USUARIO_ID: ' || SQLERRM);
            END IF;
    END SP_GET_PASSKEY_USUARIO_ID;
    
    PROCEDURE SP_SET_PASSKEY_CREDENCIAL(
        PA_CREDENTIAL_ID IN NVARCHAR2,
        PA_WEBAUTHN_USER_ID IN NVARCHAR2,
        PA_PUBLIC_KEY IN CLOB,
        PA_SIGNATURE_COUNT IN NVARCHAR2,
        PA_CREDENTIAL_TYPE IN NVARCHAR2,
        PA_TRANSPORTS IN NVARCHAR2,
        PA_BACKUP_ELIGIBLE IN NVARCHAR2,
        PA_BACKUP_STATE IN NVARCHAR2,
        PA_UV_INITIALIZED IN NVARCHAR2,
        PA_LABEL IN NVARCHAR2,
        PA_ATTESTATION_OBJECT IN CLOB,
        PA_ATTESTATION_CLIENT_DATA IN CLOB
    ) AS
        v_webauthn_user_id RAW(32);
        v_signature_count NUMBER(19);
        v_backup_eligible NUMBER(1);
        v_backup_state NUMBER(1);
        v_uv_initialized NUMBER(1);
        v_dummy NUMBER;
    
        v_public_key_blob BLOB;
        v_attestation_object_blob BLOB;
        v_attestation_client_data_blob BLOB;
    
        FUNCTION convertir_hex_a_blob(
            p_valor CLOB
        ) RETURN BLOB AS
    
            v_blob BLOB;
            v_longitud NUMBER;
            v_posicion NUMBER := 1;
            v_fragmento VARCHAR2(4000);
            v_bytes RAW(2000);
    
        BEGIN
            IF p_valor IS NULL THEN
                RETURN NULL;
            END IF;
    
            v_longitud := DBMS_LOB.GETLENGTH(p_valor);
    
            IF MOD(v_longitud, 2) <> 0 THEN
                RAISE_APPLICATION_ERROR(
                    -20001,
                    'LA CADENA HEXADECIMAL DEBE TENER LONGITUD PAR'
                );
            END IF;
    
            DBMS_LOB.CREATETEMPORARY(v_blob, TRUE);
    
            WHILE v_posicion <= v_longitud LOOP
    
                v_fragmento := DBMS_LOB.SUBSTR(
                    p_valor,
                    4000,
                    v_posicion
                );
    
                IF v_fragmento IS NULL
                   OR NOT REGEXP_LIKE(v_fragmento, '^[A-Fa-f0-9]+$') THEN
    
                    RAISE_APPLICATION_ERROR(
                        -20001,
                        'EL VALOR CONTIENE CARACTERES HEXADECIMALES INVALIDOS'
                    );
    
                END IF;
    
                v_bytes := HEXTORAW(v_fragmento);
    
                DBMS_LOB.WRITEAPPEND(
                    v_blob,
                    UTL_RAW.LENGTH(v_bytes),
                    v_bytes
                );
    
                v_posicion := v_posicion + 4000;
    
            END LOOP;
    
            RETURN v_blob;
    
        EXCEPTION
            WHEN OTHERS THEN
                IF v_blob IS NOT NULL
                   AND DBMS_LOB.ISTEMPORARY(v_blob) = 1 THEN
                    DBMS_LOB.FREETEMPORARY(v_blob);
                END IF;
    
                RAISE;
        END convertir_hex_a_blob;
    
    
        PROCEDURE liberar_blob(
            p_blob IN OUT NOCOPY BLOB
        ) AS
        BEGIN
            IF p_blob IS NOT NULL
               AND DBMS_LOB.ISTEMPORARY(p_blob) = 1 THEN
    
                DBMS_LOB.FREETEMPORARY(p_blob);
    
            END IF;
        END liberar_blob;
    
    BEGIN
    
        IF TRIM(PA_CREDENTIAL_ID) IS NULL
           OR TRIM(PA_WEBAUTHN_USER_ID) IS NULL
           OR PA_PUBLIC_KEY IS NULL
           OR TRIM(PA_SIGNATURE_COUNT) IS NULL
           OR TRIM(PA_CREDENTIAL_TYPE) IS NULL
           OR TRIM(PA_BACKUP_ELIGIBLE) IS NULL
           OR TRIM(PA_BACKUP_STATE) IS NULL
           OR TRIM(PA_UV_INITIALIZED) IS NULL THEN
    
            RAISE_APPLICATION_ERROR(
                -20000,
                'NO SE PERMITEN VALORES VACIOS EN LOS CAMPOS OBLIGATORIOS'
            );
    
        ELSIF LENGTH(PA_CREDENTIAL_ID) > 1500 THEN
    
            RAISE_APPLICATION_ERROR(
                -20001,
                'EL CREDENTIAL_ID SUPERA LA LONGITUD PERMITIDA'
            );
    
        ELSIF NOT REGEXP_LIKE(
            PA_WEBAUTHN_USER_ID,
            '^[A-Fa-f0-9]{64}$'
        ) THEN
    
            RAISE_APPLICATION_ERROR(
                -20001,
                'EL WEBAUTHN_USER_ID NO TIENE UN FORMATO VALIDO'
            );
    
        ELSIF NOT REGEXP_LIKE(
            PA_SIGNATURE_COUNT,
            '^[0-9]{1,19}$'
        ) THEN
    
            RAISE_APPLICATION_ERROR(
                -20001,
                'EL SIGNATURE_COUNT DEBE SER NUMERICO'
            );
    
        ELSIF PA_BACKUP_ELIGIBLE NOT IN ('0', '1')
           OR PA_BACKUP_STATE NOT IN ('0', '1')
           OR PA_UV_INITIALIZED NOT IN ('0', '1') THEN
    
            RAISE_APPLICATION_ERROR(
                -20001,
                'LOS INDICADORES BOOLEANOS DEBEN SER 0 O 1'
            );
    
        ELSE
    
            v_webauthn_user_id := HEXTORAW(PA_WEBAUTHN_USER_ID);
            v_signature_count := TO_NUMBER(PA_SIGNATURE_COUNT);
            v_backup_eligible := TO_NUMBER(PA_BACKUP_ELIGIBLE);
            v_backup_state := TO_NUMBER(PA_BACKUP_STATE);
            v_uv_initialized := TO_NUMBER(PA_UV_INITIALIZED);
    
            -- Conversión de hexadecimal CLOB a BLOB
            v_public_key_blob :=
                convertir_hex_a_blob(PA_PUBLIC_KEY);
    
            v_attestation_object_blob :=
                convertir_hex_a_blob(PA_ATTESTATION_OBJECT);
    
            v_attestation_client_data_blob :=
                convertir_hex_a_blob(PA_ATTESTATION_CLIENT_DATA);
    
            SELECT 1
            INTO v_dummy
            FROM TA_PASSKEY_USUARIOS
            WHERE WEBAUTHN_USER_ID = v_webauthn_user_id;
    
            INSERT INTO TA_PASSKEY_CREDENCIALES (
                CREDENTIAL_ID,
                WEBAUTHN_USER_ID,
                PUBLIC_KEY,
                SIGNATURE_COUNT,
                CREDENTIAL_TYPE,
                TRANSPORTS,
                BACKUP_ELIGIBLE,
                BACKUP_STATE,
                UV_INITIALIZED,
                LABEL,
                ATTESTATION_OBJECT,
                ATTESTATION_CLIENT_DATA_JSON
            )
            VALUES (
                PA_CREDENTIAL_ID,
                v_webauthn_user_id,
                v_public_key_blob,
                v_signature_count,
                PA_CREDENTIAL_TYPE,
                PA_TRANSPORTS,
                v_backup_eligible,
                v_backup_state,
                v_uv_initialized,
                PA_LABEL,
                v_attestation_object_blob,
                v_attestation_client_data_blob
            );
    
            -- Liberar los BLOB temporales
            liberar_blob(v_public_key_blob);
            liberar_blob(v_attestation_object_blob);
            liberar_blob(v_attestation_client_data_blob);
    
            DBMS_OUTPUT.PUT_LINE(
                'CREDENCIAL PASSKEY REGISTRADA EXITOSAMENTE'
            );
    
        END IF;
    
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
    
            liberar_blob(v_public_key_blob);
            liberar_blob(v_attestation_object_blob);
            liberar_blob(v_attestation_client_data_blob);
    
            RAISE_APPLICATION_ERROR(
                -20002,
                'NO EXISTE LA IDENTIDAD PASSKEY ASOCIADA'
            );
    
        WHEN DUP_VAL_ON_INDEX THEN
    
            liberar_blob(v_public_key_blob);
            liberar_blob(v_attestation_object_blob);
            liberar_blob(v_attestation_client_data_blob);
    
            RAISE_APPLICATION_ERROR(
                -20003,
                'LA CREDENCIAL PASSKEY YA EXISTE'
            );
    
        WHEN OTHERS THEN
    
            liberar_blob(v_public_key_blob);
            liberar_blob(v_attestation_object_blob);
            liberar_blob(v_attestation_client_data_blob);
    
            IF SQLCODE BETWEEN -20999 AND -20000 THEN
                RAISE;
            ELSE
                RAISE_APPLICATION_ERROR(
                    -20099,
                    'ERROR EN SP_SET_PASSKEY_CREDENCIAL: ' || SQLERRM
                );
            END IF;
    
    END SP_SET_PASSKEY_CREDENCIAL;

    PROCEDURE SP_GET_PASSKEY_CREDENCIAL(
        PA_CREDENTIAL_ID IN NVARCHAR2,
        REC_CURSOR OUT SYS_REFCURSOR
    ) AS
        v_dummy NUMBER;
    BEGIN
        IF TRIM(PA_CREDENTIAL_ID) IS NULL THEN
            RAISE_APPLICATION_ERROR(-20000, 'NO SE PERMITEN VALORES VACIOS');

            SELECT 1
            INTO v_dummy
            FROM TA_PASSKEY_CREDENCIALES
            WHERE CREDENTIAL_ID = PA_CREDENTIAL_ID;

            OPEN REC_CURSOR FOR
                SELECT
                    CREDENTIAL_ID,
                    WEBAUTHN_USER_ID,
                    PUBLIC_KEY,
                    SIGNATURE_COUNT,
                    CREDENTIAL_TYPE,
                    TRANSPORTS,
                    BACKUP_ELIGIBLE,
                    BACKUP_STATE,
                    UV_INITIALIZED,
                    LABEL,
                    ATTESTATION_OBJECT,
                    ATTESTATION_CLIENT_DATA_JSON
                FROM TA_PASSKEY_CREDENCIALES
                WHERE CREDENTIAL_ID = PA_CREDENTIAL_ID;

        END IF;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RAISE_APPLICATION_ERROR(-20002, 'LA CREDENCIAL PASSKEY NO EXISTE');

        WHEN OTHERS THEN
            IF SQLCODE BETWEEN -20999 AND -20000 THEN
                RAISE;
            ELSE
                RAISE_APPLICATION_ERROR(-20099, 'ERROR EN SP_GET_PASSKEY_CREDENCIAL: ' || SQLERRM);
            END IF;
    END SP_GET_PASSKEY_CREDENCIAL;

    PROCEDURE SP_GET_PASSKEY_CREDENCIALES(
        PA_WEBAUTHN_USER_ID IN NVARCHAR2,
        REC_CURSOR OUT SYS_REFCURSOR
    ) AS
        v_webauthn_user_id RAW(32);
        v_dummy NUMBER;
    BEGIN
        IF TRIM(PA_WEBAUTHN_USER_ID) IS NULL THEN
            RAISE_APPLICATION_ERROR(-20000, 'NO SE PERMITEN VALORES VACIOS');

        ELSIF NOT REGEXP_LIKE(PA_WEBAUTHN_USER_ID, '^[A-Fa-f0-9]{64}$') THEN
            RAISE_APPLICATION_ERROR(-20001, 'EL WEBAUTHN_USER_ID NO TIENE UN FORMATO VALIDO');
        ELSE
            v_webauthn_user_id := HEXTORAW(PA_WEBAUTHN_USER_ID);

            SELECT 1
            INTO v_dummy
            FROM TA_PASSKEY_CREDENCIALES
            WHERE WEBAUTHN_USER_ID = v_webauthn_user_id
              AND ROWNUM = 1;

            OPEN REC_CURSOR FOR
                SELECT
                    CREDENTIAL_ID,
                    WEBAUTHN_USER_ID,
                    PUBLIC_KEY,
                    SIGNATURE_COUNT,
                    CREDENTIAL_TYPE,
                    TRANSPORTS,
                    BACKUP_ELIGIBLE,
                    BACKUP_STATE,
                    UV_INITIALIZED,
                    LABEL,
                    ATTESTATION_OBJECT,
                    ATTESTATION_CLIENT_DATA_JSON
                FROM TA_PASSKEY_CREDENCIALES
                WHERE WEBAUTHN_USER_ID = v_webauthn_user_id;

        END IF;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RAISE_APPLICATION_ERROR(-20002, 'EL USUARIO NO TIENE CREDENCIALES PASSKEY REGISTRADAS');

        WHEN OTHERS THEN
            IF SQLCODE BETWEEN -20999 AND -20000 THEN
                RAISE;
            ELSE
                RAISE_APPLICATION_ERROR(-20099, 'ERROR EN SP_GET_PASSKEY_CREDENCIALES: ' || SQLERRM);
            END IF;
    END SP_GET_PASSKEY_CREDENCIALES;

    PROCEDURE SP_UPD_PASSKEY_SIGN_COUNT(
        PA_CREDENTIAL_ID IN NVARCHAR2,
        PA_SIGNATURE_COUNT IN NVARCHAR2
    ) AS
        v_signature_count NUMBER(19);
        v_dummy NUMBER;
    BEGIN
        IF TRIM(PA_CREDENTIAL_ID) IS NULL
           OR TRIM(PA_SIGNATURE_COUNT) IS NULL THEN

            RAISE_APPLICATION_ERROR(
                -20000,
                'NO SE PERMITEN VALORES VACIOS'
            );

        ELSIF NOT REGEXP_LIKE(PA_SIGNATURE_COUNT, '^[0-9]{1,19}$') THEN

            RAISE_APPLICATION_ERROR(-20001, 'EL SIGNATURE_COUNT DEBE SER NUMERICO');

        ELSE
            v_signature_count := TO_NUMBER(PA_SIGNATURE_COUNT);

            SELECT 1
            INTO v_dummy
            FROM TA_PASSKEY_CREDENCIALES
            WHERE CREDENTIAL_ID = PA_CREDENTIAL_ID;

            UPDATE TA_PASSKEY_CREDENCIALES
            SET SIGNATURE_COUNT = v_signature_count
            WHERE CREDENTIAL_ID = PA_CREDENTIAL_ID;

            DBMS_OUTPUT.PUT_LINE('SIGNATURE_COUNT ACTUALIZADO EXITOSAMENTE');
        END IF;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RAISE_APPLICATION_ERROR(-20002, 'LA CREDENCIAL PASSKEY NO EXISTE');

        WHEN OTHERS THEN
            IF SQLCODE BETWEEN -20999 AND -20000 THEN
                RAISE;
            ELSE
                RAISE_APPLICATION_ERROR(-20099, 'ERROR EN SP_UPD_PASSKEY_SIGN_COUNT: ' || SQLERRM);
            END IF;
    END SP_UPD_PASSKEY_SIGN_COUNT;

    PROCEDURE SP_DEL_PASSKEY_CREDENCIAL(
        PA_CREDENTIAL_ID IN NVARCHAR2
    ) AS
    BEGIN
        IF TRIM(PA_CREDENTIAL_ID) IS NULL THEN
            RAISE_APPLICATION_ERROR(
                -20000,
                'NO SE PERMITEN VALORES VACIOS'
            );
        END IF;

        DELETE FROM TA_PASSKEY_CREDENCIALES
        WHERE CREDENTIAL_ID = PA_CREDENTIAL_ID;

        IF SQL%ROWCOUNT = 0 THEN
            RAISE_APPLICATION_ERROR(-20002, 'LA CREDENCIAL PASSKEY NO EXISTE');
        END IF;

        DBMS_OUTPUT.PUT_LINE('CREDENCIAL PASSKEY ELIMINADA EXITOSAMENTE');

    EXCEPTION
        WHEN OTHERS THEN
            IF SQLCODE BETWEEN -20999 AND -20000 THEN
                RAISE;
            ELSE
                RAISE_APPLICATION_ERROR(
                    -20099,
                    'ERROR EN SP_DEL_PASSKEY_CREDENCIAL: ' || SQLERRM
                );
            END IF;
    END SP_DEL_PASSKEY_CREDENCIAL;

    PROCEDURE SP_DEL_PASSKEY_USUARIO(
        PA_ID_USUARIO IN NVARCHAR2
    ) AS
        v_id_usuario NUMBER;
        v_webauthn_user_id RAW(32);
    BEGIN
        IF TRIM(PA_ID_USUARIO) IS NULL THEN
            RAISE_APPLICATION_ERROR(-20000, 'NO SE PERMITEN VALORES VACIOS');

        ELSIF NOT REGEXP_LIKE(PA_ID_USUARIO, '^[0-9]+$') THEN
            RAISE_APPLICATION_ERROR(-20001, 'EL ID DE USUARIO TIENE QUE SER NUMERICO');
        ELSE
            v_id_usuario := TO_NUMBER(PA_ID_USUARIO);

            SELECT WEBAUTHN_USER_ID
            INTO v_webauthn_user_id
            FROM TA_PASSKEY_USUARIOS
            WHERE ID_USUARIO = v_id_usuario;

            DELETE FROM TA_PASSKEY_CREDENCIALES
            WHERE WEBAUTHN_USER_ID = v_webauthn_user_id;

            DELETE FROM TA_PASSKEY_USUARIOS
            WHERE ID_USUARIO = v_id_usuario;

            DBMS_OUTPUT.PUT_LINE('IDENTIDAD PASSKEY Y CREDENCIALES ELIMINADAS');
        END IF;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RAISE_APPLICATION_ERROR(-20002, 'EL USUARIO NO TIENE IDENTIDAD PASSKEY REGISTRADA');

        WHEN OTHERS THEN
            IF SQLCODE BETWEEN -20999 AND -20000 THEN
                RAISE;
            ELSE
                RAISE_APPLICATION_ERROR(-20099, 'ERROR EN SP_DEL_PASSKEY_USUARIO: ' || SQLERRM);
            END IF;
    END SP_DEL_PASSKEY_USUARIO;

END PA_USUARIO_PASSKEY;