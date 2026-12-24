package com.example.mybatis.values;

public class GeneralValue {

    //------------------------------------------EMPLEADO---------------------------------------------------
    
    public static final String SP_GETEMPLEADOS
            = "{ call PA_EMPLEADOS.SP_GETEMPLEADOS ("
            + "  #{rec_cursor, mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETEMPLEADOS}"
            + ") "
            + "}";
        
    public static final String SP_INSERT_EMPLEADOS
            = "{ call PA_EMPLEADOS.SP_INSERT_EMPLEADOS ("
            + "  #{PA_TELEFONO, mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_APELLIDO,  mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_NOMBRE,    mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_SECCION,   mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_SUELDO,    mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";
        
    public static final String SP_UPDATE_EMPLEADO
            = "{ call PA_EMPLEADOS.SP_UPDATE_EMPLEADO ("
            + "  #{PA_ID,        mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_SECCION,   mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_SUELDO,    mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_GETEMPLEADO
            = "{ call PA_EMPLEADOS.SP_GETEMPLEADO ("
            + "  #{rec_cursor, mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETEMPLEADO},"
            + "  #{PA_EMPLEADO,    mode=IN, jdbcType=VARCHAR}"
            + ") "
            + "}";
    
    //----------------------------------------------COMPAÑIA----------------------------------------------------
    
    public static final String SP_GETCOMPANIA
            = "{ call PA_COMPANIA.SP_GETCOMPANIA ("
            + "  #{rec_cursor, mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETCOMPANIA}"
            + ") "
            + "}";
        
    public static final String SP_SETCOMPANIA
            = "{ call PA_COMPANIA.SP_SETCOMPANIA ("
            + "  #{PA_NOMBRE,      mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_APELLIDO,    mode=IN, jdbcType=VARCHAR},"            
            + "  #{PA_RFC,         mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_EMPRESA,     mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_NOTA,        mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_TRIMESTRE,   mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_GETNUMEMPLEADO
            = "{ call PA_COMPANIA.SP_GETEMPLEADO ("
            + "  #{rec_cursor,     mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETNUMEMPLEADO},"
            + "  #{PA_EMPLEADO,    mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";
    
    //-----------------------------------------DOCUMENTOS----------------------------------------------------------------
    public static final String SP_GETDOCUMENTOS
            = "{ call PA_DOCUMENTO.SP_GETDOCUMENTOS ("
            + "  #{rec_cursor,  mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETDOCUMENTOS}"
            + ") "
            + "}";
    
    public static final String SP_GETSTATUS
            = "{ call PA_DOCUMENTO.SP_GETSTATUS ("
            + "  #{rec_cursor,  mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETSTATUS}"
            + ")"
            + "}";

    public static final String SP_GETNOMINA
            = "{ call PA_DOCUMENTO.SP_GETNOMINA ("
            + "  #{rec_cursor, mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETNOMINA},"
            + "  #{PA_EMPLEADO,    mode=IN, jdbcType=VARCHAR}"
            + ") "
            + "}";

    public static final String SP_GETSTATUS_UNO
            = "{ call PA_DOCUMENTO.SP_GETSTATUS_UNO ("
            + "  #{rec_cursor,  mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETSTATUS_UNO}"
            + ")"
            + "}";

    public static final String SP_GETSTATUS_DOS
            = "{ call PA_DOCUMENTO.SP_GETSTATUS_DOS ("
            + "  #{rec_cursor,  mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETSTATUS_DOS}"
            + ")"
            + "}";
    
    public static final String SP_SETDOCUMENTOS
            = "{ call PA_DOCUMENTO.SP_SETDOCUMENTOS ("
            + "  #{PA_NOMBRE,     mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_APELLIDO,   mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_CORREO,     mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_STATUS,     mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";
    
    public static final String SP_UPDTDOCUMENTOS
            = "{ call PA_DOCUMENTO.SP_UPDTDOCUMENTOS ("
            + "  #{PA_EMPLEADO,   mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_DOCUMENT,   mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_STATUS,     mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_GET_STATUS_EMPLEADO
            = "{ call PA_DOCUMENTO.SP_GET_STATUS_EMPLEADO ("
            + "  #{rec_cursor,  mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GET_STATUS_EMPLEADO},"
            + "  #{PA_EMPLEADO,  mode=IN,  jdbcType=VARCHAR}"
            + ")}";

    public static final String SP_GETDOCUMENTO
            = "{ call PA_DOCUMENTO.SP_GETDOCUMENTO ("
            + "  #{rec_cursor,  mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETDOCUMENTO},"
            + "  #{PA_EMPLEADO,  mode=IN,  jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_GETUSUARIO
            = "{ call PA_USUARIOS.SP_GETUSUARIO ("
            + "  #{rec_cursor,  mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETUSUARIO},"
            + "  #{PA_USER,     mode=IN, jdbcType=VARCHAR}"
            + ")}";

    public static final String SP_GETUSUARIOS
            = "{ call PA_USUARIOS.SP_GETUSUARIOS ("
            + "  #{rec_cursor,  mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GETUSUARIOS}"
            + ")}";

    public static final String SP_UPDTPASSWORD
            = "{ call PA_USUARIOS.SP_UPDTPASSWORD ("
            + "  #{PA_USER,     mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_PASSWORD, mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_SETUSUARIO
            = "{ call PA_USUARIOS.SP_SETUSUARIO ("
            + "  #{PA_USER,     mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_PASSWORD, mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_NOMBRE,   mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_ROL,      mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_UPTUSUARIO
            = "{ call PA_USUARIOS.SP_UPTUSUARIO ("
            + "  #{PA_ID,       mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_USER,     mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_PASSWORD, mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_NOMBRE,   mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_ROL,      mode=IN, jdbcType=VARCHAR}"
            + ")}";

    public static final String SP_DELUSUARIO
            = "{ call PA_USUARIOS.SP_DELUSUARIO("
            + " #{PA_USER,  mode=IN, jdbcType=VARCHAR}"
            + ")}";

    public static final String SP_UNIVERSAL
            = "{ call SP_UNIVERSAL ("
            + "  #{PA_NOMBRE,     mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_APELLIDO,   mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_EMPLEADO,   mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_BORRADO_UNIVERSAL
            = "{ call SP_BORRADO_UNIVERSAL("
            + " #{PA_EMPLEADO,  mode=IN, jdbcType=CLOB}"
            + ")}";

    //-----------------------------------------PASSKEY------------------------------------------------

    public static final String SP_SET_PASSKEY_USUARIO
            = "{ call PA_USUARIO_PASSKEY.SP_SET_PASSKEY_USUARIO ("
            + "  #{PA_ID_USUARIO,         mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_WEBAUTHN_USER_ID,   mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_GET_PASSKEY_USUARIO
            = "{ call PA_USUARIO_PASSKEY.SP_GET_PASSKEY_USUARIO ("
            + "  #{PA_USERNAME, mode=IN, jdbcType=VARCHAR},"
            + "  #{rec_cursor,  mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GET_PASSKEY_USUARIO}"
            + ")}";

    public static final String SP_GET_PASSKEY_USUARIO_ID
            = "{ call PA_USUARIO_PASSKEY.SP_GET_PASSKEY_USUARIO_ID ("
            + "  #{PA_WEBAUTHN_USER_ID, mode=IN, jdbcType=VARCHAR},"
            + "  #{rec_cursor,          mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GET_PASSKEY_USUARIO_ID}"
            + ")}";

    public static final String SP_SET_PASSKEY_CREDENCIAL
            = "{ call PA_USUARIO_PASSKEY.SP_SET_PASSKEY_CREDENCIAL ("
            + "  #{PA_CREDENTIAL_ID,             mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_WEBAUTHN_USER_ID,           mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_PUBLIC_KEY,                 mode=IN, jdbcType=CLOB},"
            + "  #{PA_SIGNATURE_COUNT,            mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_CREDENTIAL_TYPE,            mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_TRANSPORTS,                 mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_BACKUP_ELIGIBLE,            mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_BACKUP_STATE,               mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_UV_INITIALIZED,             mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_LABEL,                      mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_ATTESTATION_OBJECT,         mode=IN, jdbcType=CLOB},"
            + "  #{PA_ATTESTATION_CLIENT_DATA,    mode=IN, jdbcType=CLOB}"
            + ")"
            + "}";

    public static final String SP_GET_PASSKEY_CREDENCIAL
            = "{ call PA_USUARIO_PASSKEY.SP_GET_PASSKEY_CREDENCIAL ("
            + "  #{PA_CREDENTIAL_ID, mode=IN, jdbcType=VARCHAR},"
            + "  #{rec_cursor,       mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GET_PASSKEY_CREDENCIAL}"
            + ")}";

    public static final String SP_GET_PASSKEY_CREDENCIALES
            = "{ call PA_USUARIO_PASSKEY.SP_GET_PASSKEY_CREDENCIALES ("
            + "  #{PA_WEBAUTHN_USER_ID, mode=IN, jdbcType=VARCHAR},"
            + "  #{rec_cursor,          mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GET_PASSKEY_CREDENCIALES}"
            + ")}";

    public static final String SP_UPD_PASSKEY_SIGN_COUNT
            = "{ call PA_USUARIO_PASSKEY.SP_UPD_PASSKEY_SIGN_COUNT ("
            + "  #{PA_CREDENTIAL_ID,  mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_SIGNATURE_COUNT, mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_DEL_PASSKEY_CREDENCIAL
            = "{ call PA_USUARIO_PASSKEY.SP_DEL_PASSKEY_CREDENCIAL ("
            + "  #{PA_CREDENTIAL_ID, mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_DEL_PASSKEY_USUARIO
            = "{ call PA_USUARIO_PASSKEY.SP_DEL_PASSKEY_USUARIO ("
            + "  #{PA_ID_USUARIO, mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

    public static final String SP_GET_PASSKEY_ESTADO
            = "{ call PA_USUARIO_PASSKEY.SP_GET_PASSKEY_ESTADO ("
            + "  #{PA_USERNAME, mode=IN, jdbcType=VARCHAR},"
            + "  #{rec_cursor,  mode=OUT, jdbcType=CURSOR, javaType=ResultSet, resultMap=r_SP_GET_PASSKEY_ESTADO}"
            + ")"
            + "}";

    public static final String SP_UPD_PASSKEY_ENABLED
            = "{ call PA_USUARIO_PASSKEY.SP_UPD_PASSKEY_ENABLED ("
            + "  #{PA_USERNAME,  mode=IN, jdbcType=VARCHAR},"
            + "  #{PA_PASSKEY_ENABLED, mode=IN, jdbcType=VARCHAR}"
            + ")"
            + "}";

}
