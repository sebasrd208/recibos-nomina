package com.example.mybatis.controller;

import java.util.Map;
import java.util.List;
import com.example.mybatis.dto.PasskeyDTO;
import com.example.mybatis.dto.UsuariosDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.example.mybatis.dto.UsuarioSesionDTO;
import com.example.mybatis.service.PassKeyService;
import com.example.mybatis.service.UsuariosService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin
public class UsuariosController {

    @Autowired
    UsuariosService service;

    @Autowired
    PassKeyService passKeyService;

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody UsuariosDTO dto) {
        service.insertarUsuarios(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Registro exitoso"));
    }

    @PutMapping("/editar")
    public ResponseEntity<?> editar(@RequestBody UsuariosDTO dto) {
        service.actualizarUsuarios(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Actualización exitosa"));
    }

    @PutMapping("/actualizar-password")
    public ResponseEntity<?> actualizarPassword(@RequestParam String username, @RequestParam String password){
        service.actualizarPassword(username, password);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Se actualizó la contraseña del usuario "+username));
    }

    @GetMapping("/username")
    public ResponseEntity<?> mostrarUsuario(@RequestParam String usuario) {
        UsuariosDTO username = service.obtenerUsuario(usuario);
        return ResponseEntity.ok(username);
    }

    @GetMapping
    public ResponseEntity<?> mostrarUsuarios() {
        List<UsuariosDTO> usuarios = service.obtenerUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String usuario, @RequestParam String password) {
        UsuariosDTO username = service.login(usuario, password);
        return ResponseEntity.ok(username);
    }

    @DeleteMapping("/eliminar")
    public ResponseEntity<?> eliminar(@RequestParam String username) {
        service.borrarUsuario(username);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("mensaje", "Usuario eliminado de manera exitosa"));
    }

    @GetMapping("/passkey/disponible")
    public ResponseEntity<?> passkeyDisponible(@RequestParam String usuario) {
        boolean tienePasskey = passKeyService.tienePasskey(usuario);
        return ResponseEntity.ok(Map.of("tienePasskey", tienePasskey));
    }

    @GetMapping("/sesion")
    public ResponseEntity<?> obtenerSesion(Authentication authentication) {

        if (authentication == null ||
                !authentication.isAuthenticated() ||
                authentication instanceof AnonymousAuthenticationToken) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        UsuarioSesionDTO usuario =
                service.obtenerUsuarioSesion(authentication.getName());

        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/passkey/estado")
    public ResponseEntity<?> buscarEstado(@RequestParam String username){
        PasskeyDTO passkey = passKeyService.obtenerPasskey(username);
        return ResponseEntity.status(HttpStatus.OK).body(passkey);
    }

    @PutMapping("/passkey/estado")
    public ResponseEntity<?> actualizarEstado(@RequestBody PasskeyDTO dto){
        passKeyService.actualizarPasskey(dto);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("mensaje", "Se actualizó el passkey del usuario "+dto.getUsername()));
    }
}
