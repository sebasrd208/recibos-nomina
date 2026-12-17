package com.example.mybatis.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import com.example.mybatis.dto.EmpleadoDTO;
import com.example.mybatis.dto.SueldoNetoDTO;
import org.springframework.http.ResponseEntity;
import com.example.mybatis.service.EnvioService;
import com.example.mybatis.service.EmpleadoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/empleados")
@CrossOrigin
public class EmpleadoController {

    @Autowired
    EmpleadoService servicio;

    @Autowired
    EnvioService servicioE;

    @GetMapping("/mostrar")
    public ResponseEntity<?> mostrar() {
        List<EmpleadoDTO> lista = servicio.obtenerEmpleados();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/sueldo")
    public ResponseEntity<?> mostrarSueldo(@RequestParam String numEmpleado) {
        SueldoNetoDTO usuario = servicio.obtenerSueldo(numEmpleado);
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/buscar")
    public ResponseEntity<?> buscar(@RequestParam String numEmpleado) {
        EmpleadoDTO usuario = servicio.byNumEmpleado(numEmpleado);
        return ResponseEntity.ok(usuario);
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody EmpleadoDTO dto) {
        servicio.insertarEmpleados(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("{\"Mensaje\":\"Registro exitoso\"}");
    }

    @PutMapping("/actualizar")
    public ResponseEntity<?> actualizar(@RequestBody EmpleadoDTO dto) {
        servicio.actualizarEmpleados(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("{\"Mensaje\":\"Actualización exitoso\"}");
    }

    @PostMapping("/enviar")
    public ResponseEntity<String> enviarCorreo(@RequestParam String correo, @RequestParam String nombre) {
        servicioE.envioCorreoAdjunto(correo, nombre);
        return ResponseEntity.ok("Correo enviado correctamente a " + correo);
    }
}
