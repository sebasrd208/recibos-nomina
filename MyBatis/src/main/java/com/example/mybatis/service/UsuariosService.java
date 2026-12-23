package com.example.mybatis.service;

import java.util.Map;
import java.util.List;
import java.util.HashMap;
import com.example.mybatis.dto.UsuariosDTO;
import org.springframework.stereotype.Service;
import com.example.mybatis.dto.UsuarioSesionDTO;
import com.example.mybatis.mappers.MapeoGeneral;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.userdetails.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@Service
public class UsuariosService implements UserDetailsService {

    @Autowired
    MapeoGeneral mapeo;

    @Autowired
    PasswordEncoder encoder;

    public UsuariosDTO obtenerUsuario(String usuario) {
        Map<String, Object> params = new HashMap<>();
        params.put("PA_USER", usuario);
        mapeo.SP_GETUSUARIO(params);

        List<UsuariosDTO> usuarios = (List<UsuariosDTO>) params.get("rec_cursor");

        return usuarios == null || usuarios.isEmpty()
                ? null
                : usuarios.get(0);
    }

    public List<UsuariosDTO> obtenerUsuarios() {
        Map<String, Object> params = new HashMap<>();
        mapeo.SP_GETUSUARIOS(params);

        List<UsuariosDTO> usuarios = (List<UsuariosDTO>) params.get("rec_cursor");

        return usuarios;
    }

    public UsuariosDTO login(String usuario, String password) {

        UsuariosDTO user = obtenerUsuario(usuario);

        if (user == null) {
            throw new RuntimeException("No existe el usuario");
        }

        if (!encoder.matches(password, user.getPassword())) {
            throw new BadCredentialsException("Datos de acceso incorrectos");
        }

        return user;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UsuariosDTO usuario = obtenerUsuario(username);

        if(usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }

        return User.builder()
                .username(usuario.getUsuario())
                .password(usuario.getPassword())
                .roles(String.valueOf(usuario.getRol()))
                .build();
    }

    public void insertarUsuarios(UsuariosDTO dto) {
        Map<String, Object> params = new HashMap<>();
        params.put("PA_USER", dto.getUsuario());
        params.put("PA_PASSWORD", encoder.encode(dto.getPassword()));
        params.put("PA_NOMBRE", dto.getNombreCompleto());
        params.put("PA_ROL", String.valueOf(dto.getRol()));

        try {
            mapeo.SP_SETUSUARIO(params);
        } catch (DataAccessException s) {
            throw new RuntimeException(s.getMostSpecificCause().getMessage());
        }
    }

    public void actualizarUsuarios(UsuariosDTO dto) {
        UsuariosDTO usuarioActual = obtenerUsuario(dto.getUsuario());

        Map<String, Object> params = new HashMap<>();
        params.put("PA_ID", dto.getIdUsuario());
        params.put("PA_USER", dto.getUsuario());
        params.put("PA_PASSWORD", usuarioActual.getPassword());
        params.put("PA_NOMBRE", dto.getNombreCompleto());
        params.put("PA_ROL", String.valueOf(dto.getRol()));

        try {
            mapeo.SP_UPTUSUARIO(params);
        } catch (DataAccessException s) {
            throw new RuntimeException(s.getMostSpecificCause().getMessage());
        }
    }

    public void actualizarPassword(String username, String password){
        Map<String, Object> params = new HashMap<>();
        params.put("PA_USER", username);
        params.put("PA_PASSWORD", encoder.encode(password));

        try {
            mapeo.SP_UPDTPASSWORD(params);
        } catch (DataAccessException s) {
                throw new RuntimeException(s.getMostSpecificCause().getMessage());
        }
    }

    public void borrarUsuario(String username){
        Map<String, Object> params = new HashMap<>();
        params.put("PA_USER", username);

        try {
            mapeo.SP_DELUSUARIO(params);
        } catch (DataAccessException s) {
            throw new RuntimeException(s.getMostSpecificCause().getMessage());
        }
    }

    public UsuarioSesionDTO obtenerUsuarioSesion(String username) {

        UsuariosDTO usuario = obtenerUsuario(username);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }

        UsuarioSesionDTO dto = new UsuarioSesionDTO();

        dto.setIdUsuario(usuario.getIdUsuario());
        dto.setUsuario(usuario.getUsuario());
        dto.setNombreCompleto(usuario.getNombreCompleto());
        dto.setRol(usuario.getRol());

        return dto;
    }
}
