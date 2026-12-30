package com.example.mybatis.controller;

import java.util.List;
import java.util.Map;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.Test;
import com.example.mybatis.dto.Rol;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import com.example.mybatis.dto.UsuariosDTO;
import org.springframework.http.HttpStatus;
import static org.mockito.Mockito.doNothing;
import org.springframework.http.ResponseEntity;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.mybatis.service.UsuariosService;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class UsuariosControllerTest {

    @Mock
    UsuariosService service;

    @InjectMocks
    UsuariosController controller;

    @Test
    void guardar_debeRetornarCreatedSiInsertaCorrectamente() {

        UsuariosDTO dto = new UsuariosDTO();

        doNothing().when(service).insertarUsuarios(dto);

        ResponseEntity<?> respuesta = controller.guardar(dto);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals(
                Map.of("mensaje", "Registro exitoso"),
                respuesta.getBody()
        );

        verify(service).insertarUsuarios(dto);
    }

    @Test
    void editar_debeRetornarCreatedSiActualizoCorrectamente() {

        UsuariosDTO dto = new UsuariosDTO();

        doNothing().when(service).actualizarUsuarios(dto);

        ResponseEntity<?> respuesta = controller.editar(dto);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals(
                Map.of("mensaje", "Actualización exitosa"),
                respuesta.getBody()
        );

        verify(service).actualizarUsuarios(dto);
    }

    @Test
    void actualizarPassword_debeRetornarCreatedSiActualizoPasswordCorrectamente() {

        String username="Sebastián", password="249901";
        doNothing().when(service).actualizarPassword(username, password);

        ResponseEntity<?> respuesta = controller.actualizarPassword(username, password);
        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(Map.of("mensaje", "Se actualizó la contraseña del usuario "+username),
                respuesta.getBody()
        );

        verify(service).actualizarPassword(username, password);
    }

    @Test
    void mostrarUsuario_debeRetornarUsuarioConStatus200() {

        UsuariosDTO dto=new UsuariosDTO();
        String usuario = "Erick";

        when(service.obtenerUsuario(usuario))
                .thenReturn(dto);

        ResponseEntity<?> respuesta = controller.mostrarUsuario(usuario);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(dto, respuesta.getBody());

        verify(service).obtenerUsuario(usuario);
    }

    @Test
    void mostrarUsuarios_debeRetornarListaConStatus200() {

        List<UsuariosDTO> lista = List.of(new UsuariosDTO());
        when(service.obtenerUsuarios()).thenReturn(lista);

        ResponseEntity<?> respuesta = controller.mostrarUsuarios();

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(lista, respuesta.getBody());

        verify(service).obtenerUsuarios();
    }

    @Test
    void login_debeRetornarOkSiCredencialesSonCorrectas() {

        String usuario = "Sebastian", password = "249901";

        UsuariosDTO usuarioDTO = new UsuariosDTO();
        usuarioDTO.setUsuario("Sebastian");
        usuarioDTO.setRol(Rol.ADMIN);

        when(service.login("Sebastian", "249901"))
                .thenReturn(usuarioDTO);

        ResponseEntity<?> respuesta =
                controller.login(usuario, password);

        assertEquals(
                HttpStatus.OK,
                respuesta.getStatusCode()
        );

        assertEquals(
                usuarioDTO,
                respuesta.getBody()
        );

        verify(service).login("Sebastian", "249901");
    }

    @Test
    void eliminar_debeRetornarCreatedSiSeEliminoCorrectamente() {
        String username = "Mikari";

        doNothing().when(service).borrarUsuario(username);

        ResponseEntity<?> respuesta = controller.eliminar(username);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals(
                Map.of("mensaje", "Usuario eliminado de manera exitosa"),
                respuesta.getBody()
        );

        verify(service).borrarUsuario(username);
    }

}
