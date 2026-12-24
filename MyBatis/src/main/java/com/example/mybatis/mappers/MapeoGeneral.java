package com.example.mybatis.mappers;

import java.util.Map;
import org.apache.ibatis.type.JdbcType;
import com.example.mybatis.dto.EmpleadoDTO;
import com.example.mybatis.dto.CompaniaDTO;
import com.example.mybatis.dto.DocumentoDTO;
import com.example.mybatis.dto.PasskeyDTO;
import com.example.mybatis.dto.UsuariosDTO;
import com.example.mybatis.dto.SueldoNetoDTO;
import com.example.mybatis.dto.PasskeyUsuarioDTO;
import com.example.mybatis.dto.PasskeyCredencialDTO;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import com.example.mybatis.values.GeneralValue;
import org.apache.ibatis.mapping.StatementType;
import org.apache.ibatis.annotations.ResultType;
import com.example.mybatis.config.HexBlobTypeHandler;


@Mapper
public interface MapeoGeneral {

    //EMPLEADOS
    @Results(
            id = "r_SP_GETEMPLEADOS",
            value = {
                @Result(property = "idEmpleado", column = "ID_EMPLEADO", id = true),
                @Result(property = "telefono", column = "TELEFONO"),
                @Result(property = "apellido", column = "APELLIDO"),
                @Result(property = "nombre", column = "NOMBRE"),
                @Result(property = "seccion", column = "SECCION"),
                @Result(property = "sueldo", column = "SUELDO"),
                @Result(property = "numEmpleado", column = "NUM_EMPLEADO")
            }
    )
    @Select(GeneralValue.SP_GETEMPLEADOS)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(EmpleadoDTO.class)
    void SP_GETEMPLEADOS(Map<String, Object> params);

    @Results(
            id = "r_SP_GETEMPLEADO",
            value = {
                    @Result(property = "idEmpleado", column = "ID_EMPLEADO", id = true),
                    @Result(property = "telefono", column = "TELEFONO"),
                    @Result(property = "apellido", column = "APELLIDO"),
                    @Result(property = "nombre", column = "NOMBRE"),
                    @Result(property = "seccion", column = "SECCION"),
                    @Result(property = "sueldo", column = "SUELDO"),
                    @Result(property = "numEmpleado", column = "NUM_EMPLEADO")
            }
    )
    @Select(GeneralValue.SP_GETEMPLEADO)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(EmpleadoDTO.class)
    void SP_GETEMPLEADO(Map<String, Object> params);

    @Select(GeneralValue.SP_INSERT_EMPLEADOS)
    @Options(statementType = StatementType.CALLABLE)
    void SP_INSERT_EMPLEADOS(Map<String, Object> params);

    @Select(GeneralValue.SP_UPDATE_EMPLEADO)
    @Options(statementType = StatementType.CALLABLE)
    void SP_UPDATE_EMPLEADO(Map<String, Object> params);
    //COMPAÑIA
    
    @Results(
            id = "r_SP_GETCOMPANIA",
            value = {
                @Result(property = "idCompania",   column = "ID_COMPANIA", id = true),
                @Result(property = "nombre",       column = "NOMBRE"),
                @Result(property = "apellido", column = "APELLIDO"),
                @Result(property = "numEmpleado", column = "NUM_EMPLEADO"),
                @Result(property = "rfc",          column = "RFC"),
                @Result(property = "compania",     column = "COMPANIA"),
                @Result(property = "nota",         column = "NOTA"),
                @Result(property = "trimestre",         column = "TRIMESTRE")
                    
            }
    )

    @Select(GeneralValue.SP_GETCOMPANIA)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(CompaniaDTO.class)
    void SP_GETCOMPANIA(Map<String, Object> params);

    @Select(GeneralValue.SP_SETCOMPANIA)
    @Options(statementType = StatementType.CALLABLE)
    void SP_SETCOMPANIA(Map<String, Object> params);

    @Results(
            id = "r_SP_GETNUMEMPLEADO",
            value = {
                    @Result(property = "idCompania",   column = "ID_COMPANIA", id = true),
                    @Result(property = "nombre",       column = "NOMBRE"),
                    @Result(property = "apellido",     column = "APELLIDO"),
                    @Result(property = "numEmpleado", column = "NUM_EMPLEADO"),
                    @Result(property = "rfc",          column = "RFC"),
                    @Result(property = "compania",     column = "COMPANIA"),
                    @Result(property = "nota",         column = "NOTA"),
                    @Result(property = "trimestre",         column = "TRIMESTRE")
            }
    )
    @Select(GeneralValue.SP_GETNUMEMPLEADO)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(CompaniaDTO.class)
    void SP_GETNUMEMPLEADO(Map<String, Object> params);

    //DOCUMENTO
    
    @Results(
            id = "r_SP_GETDOCUMENTOS",
            value = {
                @Result(property = "idDocumento",   column = "ID_DOCUMENTO", id = true),
                @Result(property = "nombre",       column = "NOMBRE"),
                @Result(property = "apellido", column = "APELLIDO"),
                @Result(property = "documento", column = "DOCUMENTO"),
                @Result(property = "numEmpleado", column = "NUM_EMPLEADO"),
                @Result(property = "correo",          column = "CORREO"),
                @Result(property = "status",     column = "STATUS")
            }
    )
    @Select(GeneralValue.SP_GETDOCUMENTOS)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(DocumentoDTO.class)
    void SP_GETDOCUMENTOS(Map<String, Object> params);

    @Results(
            id = "r_SP_GET_STATUS_EMPLEADO",
            value = {
                    @Result(property = "idDocumento",   column = "ID_DOCUMENTO", id = true),
                    @Result(property = "nombre",       column = "NOMBRE"),
                    @Result(property = "apellido", column = "APELLIDO"),
                    @Result(property = "numEmpleado", column = "NUM_EMPLEADO"),
                    @Result(property = "documento", column = "DOCUMENTO"),
                    @Result(property = "correo",          column = "CORREO"),
                    @Result(property = "status",     column = "STATUS")
            }
    )
    @Select(GeneralValue.SP_GET_STATUS_EMPLEADO)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(DocumentoDTO.class)
    void SP_GET_STATUS_EMPLEADO(Map<String, Object> params);

    @Results(
            id = "r_SP_GETSTATUS",
            value = {
                @Result(property = "idDocumento", column = "ID_DOCUMENTO", id = true),
                @Result(property = "nombre", column = "NOMBRE"),
                @Result(property = "apellido", column = "APELLIDO"),
                @Result(property = "numEmpleado", column = "NUM_EMPLEADO"),
                @Result(property = "documento", column = "DOCUMENTO"),
                @Result(property = "correo", column = "CORREO"),
                @Result(property = "status", column = "STATUS")
            }
    )
    @Select(GeneralValue.SP_GETSTATUS)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(DocumentoDTO.class)
    void SP_GETSTATUS(Map<String, Object> params);

    @Results(
            id = "r_SP_GETSTATUS_UNO",
            value = {
                    @Result(property = "idDocumento",   column = "ID_DOCUMENTO", id = true),
                    @Result(property = "nombre",       column = "NOMBRE"),
                    @Result(property = "apellido", column = "APELLIDO"),
                    @Result(property = "documento", column = "DOCUMENTO"),
                    @Result(property = "correo",          column = "CORREO"),
                    @Result(property = "status",     column = "STATUS")
            }
    )
    @Select(GeneralValue.SP_GETSTATUS_UNO)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(DocumentoDTO.class)
    void SP_GETSTATUS_UNO(Map<String, Object> params);

    @Results(
            id = "r_SP_GETSTATUS_DOS",
            value = {
                    @Result(property = "idDocumento", column = "ID_DOCUMENTO", id = true),
                    @Result(property = "nombre", column = "NOMBRE"),
                    @Result(property = "apellido", column = "APELLIDO"),
                    @Result(property = "documento", column = "DOCUMENTO"),
                    @Result(property = "correo", column = "CORREO"),
                    @Result(property = "status", column = "STATUS")
            }
    )
    @Select(GeneralValue.SP_GETSTATUS_DOS)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(DocumentoDTO.class)
    void SP_GETSTATUS_DOS(Map<String, Object> params);

    @Select(GeneralValue.SP_SETDOCUMENTOS)
    @Options(statementType = StatementType.CALLABLE)
    void SP_SETDOCUMENTOS(Map<String, Object> params);
    
    @Select(GeneralValue.SP_UPDTDOCUMENTOS)
    @Options(statementType = StatementType.CALLABLE)
    void SP_UPDTDOCUMENTOS(Map<String, Object> params);

    @Results(
            id = "r_SP_GETDOCUMENTO",
            value = {
                    @Result(property = "idDocumento", column = "ID_DOCUMENTO", id = true),
                    @Result(property = "nombre", column = "NOMBRE"),
                    @Result(property = "apellido", column = "APELLIDO"),
                    @Result(property = "documento", column = "DOCUMENTO"),
                    @Result(property = "numEmpleado", column = "NUM_EMPLEADO"),
                    @Result(property = "correo", column = "CORREO"),
                    @Result(property = "status", column = "STATUS")
            }
    )
    @Select(GeneralValue.SP_GETDOCUMENTO)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(DocumentoDTO.class)
    void SP_GETDOCUMENTO(Map<String, Object> params);

    @Results(
            id = "r_SP_GETUSUARIO",
            value = {
                    @Result(property = "idUsuario", column = "ID_USUARIO", id = true),
                    @Result(property = "usuario",        column = "USUARIO"),
                    @Result(property = "password",       column = "CONTRASENA"),
                    @Result(property = "nombreCompleto", column = "NOMBRE_COMPLETO"),
                    @Result(property = "rol",            column = "ROL")
            }
    )
    @Select(GeneralValue.SP_GETUSUARIO)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(UsuariosDTO.class)
    void SP_GETUSUARIO(Map<String, Object> params);

    @Results(
            id = "r_SP_GETUSUARIOS",
            value = {
                    @Result(property = "idUsuario",      column = "ID_USUARIO", id = true),
                    @Result(property = "usuario",        column = "USUARIO"),
                    @Result(property = "password",       column = "CONTRASENA"),
                    @Result(property = "nombreCompleto", column = "NOMBRE_COMPLETO"),
                    @Result(property = "rol",            column = "ROL")
            }
    )
    @Select(GeneralValue.SP_GETUSUARIOS)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(UsuariosDTO.class)
    void SP_GETUSUARIOS(Map<String, Object> params);

    @Select(GeneralValue.SP_SETUSUARIO)
    @Options(statementType = StatementType.CALLABLE)
    void SP_SETUSUARIO(Map<String, Object> params);

    @Select(GeneralValue.SP_UPDTPASSWORD)
    @Options(statementType = StatementType.CALLABLE)
    void SP_UPDTPASSWORD(Map<String, Object> params);

    @Select(GeneralValue.SP_UPTUSUARIO)
    @Options(statementType = StatementType.CALLABLE)
    void SP_UPTUSUARIO(Map<String, Object> params);

    @Select(GeneralValue.SP_DELUSUARIO)
    @Options(statementType = StatementType.CALLABLE)
    void SP_DELUSUARIO(Map<String, Object> params);

    @Select(GeneralValue.SP_UNIVERSAL)
    @Options(statementType = StatementType.CALLABLE)
    void SP_UNIVERSAL(Map<String, Object> params);

    @Select(GeneralValue.SP_BORRADO_UNIVERSAL)
    @Options(statementType = StatementType.CALLABLE)
    void SP_BORRADO_UNIVERSAL(Map<String, Object> params);

    @Results(
            id = "r_SP_GETNOMINA",
            value = {
                    @Result(property = "empleado.nombre", column = "NOMBRE"),
                    @Result(property = "empleado.apellido", column = "APELLIDO"),
                    @Result(property = "empleado.rfc", column = "RFC"),
                    @Result(property = "empleado.compania", column = "COMPANIA"),
                    @Result(property = "empleado.nota", column = "NOTA"),
                    @Result(property = "empleado.trimestre", column = "TRIMESTRE"),
                    @Result(property = "percepcion.sueldo", column = "SUELDO"),
                    @Result(property = "percepcion.sueldoBruto", column = "SUELDO_BRUTO"),
                    @Result(property = "deduccion.isr", column = "ISR"),
                    @Result(property = "deduccion.imss", column = "IMSS"),
                    @Result(property = "deduccion.fondoAhorro", column = "FONDO_AHORRO"),
                    @Result(property = "deduccion.totalDeducciones", column = "TOTAL_DEDUCCIONES"),
                    @Result(property = "sueldoNeto", column = "SUELDO_NET")
            }
    )
    @Select(GeneralValue.SP_GETNOMINA)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(SueldoNetoDTO.class)
    void SP_GETNOMINA(Map<String, Object> params);


    //-----------------------------------------PASSKEY------------------------------------------------

    @Results(
            id = "r_SP_GET_PASSKEY_USUARIO",
            value = {
                    @Result(property = "idPasskeyUsuario", column = "ID_PASSKEY_USUARIO", id = true),
                    @Result(property = "idUsuario", column = "ID_USUARIO"),
                    @Result(property = "webauthnUserId", column = "WEBAUTHN_USER_ID"),
                    @Result(property = "username", column = "USERNAME"),
                    @Result(property = "displayName", column = "DISPLAY_NAME"),
                    @Result(property = "fechaRegistro", column = "FECHA_REGISTRO")
            }
    )
    @Select(GeneralValue.SP_GET_PASSKEY_USUARIO)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(PasskeyUsuarioDTO.class)
    void SP_GET_PASSKEY_USUARIO(Map<String, Object> params);


    @Results(
            id = "r_SP_GET_PASSKEY_USUARIO_ID",
            value = {
                    @Result(property = "idPasskeyUsuario", column = "ID_PASSKEY_USUARIO", id = true),
                    @Result(property = "idUsuario", column = "ID_USUARIO"),
                    @Result(property = "webauthnUserId", column = "WEBAUTHN_USER_ID"),
                    @Result(property = "username", column = "USERNAME"),
                    @Result(property = "displayName", column = "DISPLAY_NAME"),
                    @Result(property = "fechaRegistro", column = "FECHA_REGISTRO")
            }
    )
    @Select(GeneralValue.SP_GET_PASSKEY_USUARIO_ID)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(PasskeyUsuarioDTO.class)
    void SP_GET_PASSKEY_USUARIO_ID(Map<String, Object> params);


    @Select(GeneralValue.SP_SET_PASSKEY_USUARIO)
    @Options(statementType = StatementType.CALLABLE)
    void SP_SET_PASSKEY_USUARIO(Map<String, Object> params);

    @Results(
            id = "r_SP_GET_PASSKEY_CREDENCIAL",
            value = {
                    @Result(property = "credentialId", column = "CREDENTIAL_ID", id = true),
                    @Result(property = "webauthnUserId", column = "WEBAUTHN_USER_ID"),
                    @Result(property = "publicKey", column = "PUBLIC_KEY", jdbcType = JdbcType.BLOB, typeHandler = HexBlobTypeHandler.class),
                    @Result(property = "signatureCount", column = "SIGNATURE_COUNT"),
                    @Result(property = "credentialType", column = "CREDENTIAL_TYPE"),
                    @Result(property = "transports", column = "TRANSPORTS"),
                    @Result(property = "backupEligible", column = "BACKUP_ELIGIBLE"),
                    @Result(property = "backupState", column = "BACKUP_STATE"),
                    @Result(property = "uvInitialized", column = "UV_INITIALIZED"),
                    @Result(property = "label", column = "LABEL"),
                    @Result(property = "attestationObject", column = "ATTESTATION_OBJECT", jdbcType = JdbcType.BLOB, typeHandler = HexBlobTypeHandler.class),
                    @Result(property = "attestationClientData", column = "ATTESTATION_CLIENT_DATA_JSON", jdbcType = JdbcType.BLOB, typeHandler = HexBlobTypeHandler.class)
            }
    )
    @Select(GeneralValue.SP_GET_PASSKEY_CREDENCIAL)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(PasskeyCredencialDTO.class)
    void SP_GET_PASSKEY_CREDENCIAL(Map<String, Object> params);

    @Results(
            id = "r_SP_GET_PASSKEY_CREDENCIALES",
            value = {
                    @Result(property = "credentialId", column = "CREDENTIAL_ID", id = true),
                    @Result(property = "webauthnUserId", column = "WEBAUTHN_USER_ID"),
                    @Result(property = "publicKey", column = "PUBLIC_KEY", jdbcType = JdbcType.BLOB, typeHandler = HexBlobTypeHandler.class),
                    @Result(property = "signatureCount", column = "SIGNATURE_COUNT"),
                    @Result(property = "credentialType", column = "CREDENTIAL_TYPE"),
                    @Result(property = "transports", column = "TRANSPORTS"),
                    @Result(property = "backupEligible", column = "BACKUP_ELIGIBLE"),
                    @Result(property = "backupState", column = "BACKUP_STATE"),
                    @Result(property = "uvInitialized", column = "UV_INITIALIZED"),
                    @Result(property = "label", column = "LABEL"),
                    @Result(property = "attestationObject", column = "ATTESTATION_OBJECT", jdbcType = JdbcType.BLOB, typeHandler = HexBlobTypeHandler.class),
                    @Result(property = "attestationClientData", column = "ATTESTATION_CLIENT_DATA_JSON", jdbcType = JdbcType.BLOB, typeHandler = HexBlobTypeHandler.class)
            }
    )
    @Select(GeneralValue.SP_GET_PASSKEY_CREDENCIALES)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(PasskeyCredencialDTO.class)
    void SP_GET_PASSKEY_CREDENCIALES(Map<String, Object> params);

    @Select(GeneralValue.SP_SET_PASSKEY_CREDENCIAL)
    @Options(statementType = StatementType.CALLABLE)
    void SP_SET_PASSKEY_CREDENCIAL(Map<String, Object> params);

    @Select(GeneralValue.SP_UPD_PASSKEY_SIGN_COUNT)
    @Options(statementType = StatementType.CALLABLE)
    void SP_UPD_PASSKEY_SIGN_COUNT(Map<String, Object> params);

    @Select(GeneralValue.SP_DEL_PASSKEY_CREDENCIAL)
    @Options(statementType = StatementType.CALLABLE)
    void SP_DEL_PASSKEY_CREDENCIAL(Map<String, Object> params);

    @Select(GeneralValue.SP_DEL_PASSKEY_USUARIO)
    @Options(statementType = StatementType.CALLABLE)
    void SP_DEL_PASSKEY_USUARIO(Map<String, Object> params);

    @Results(
            id = "r_SP_GET_PASSKEY_ESTADO",
            value = {
                    @Result(property = "username", column = "USERNAME"),
                    @Result(property = "passkeyEnabled", column = "PASSKEY_ENABLED"),
            }
    )
    @Select(GeneralValue.SP_GET_PASSKEY_ESTADO)
    @Options(statementType = StatementType.CALLABLE)
    @ResultType(PasskeyDTO.class)
    void SP_GET_PASSKEY_ESTADO(Map<String, Object> params);

    @Select(GeneralValue.SP_UPD_PASSKEY_ENABLED)
    @Options(statementType = StatementType.CALLABLE)
    void SP_UPD_PASSKEY_ENABLED(Map<String, Object> params);
}
