package com.example.mybatis.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import com.example.mybatis.dto.DocumentoDTO;
import org.springframework.http.ResponseEntity;
import com.example.mybatis.service.DocumentoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/documentos")
@CrossOrigin
public class DocumentoController {
    
    @Autowired
    DocumentoService servicio;
    
    @GetMapping("/mostrar")
    public ResponseEntity<?> mostrarDocumentos() {
        List<DocumentoDTO> lista = servicio.obtenerDocumentos();
        return ResponseEntity.ok(lista);
    }
    
    @GetMapping("/status")
    public ResponseEntity<?> mostrarStatus() {
        List<DocumentoDTO> lista = servicio.obtenerStatus();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/status-uno")
    public ResponseEntity<?> mostrarStatusUno() {
        List<DocumentoDTO> lista = servicio.obtenerStatusUno();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/status-dos")
    public ResponseEntity<?> mostrarStatusDos() {
        List<DocumentoDTO> lista = servicio.obtenerStatusDos();
        return ResponseEntity.ok(lista);
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody DocumentoDTO dto) {
        servicio.insertarDocumenctos(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("{\"Mensaje\":\"Registro exitoso\"}");
    }

    @GetMapping("/buscar")
    public ResponseEntity<?> buscar(@RequestParam String numEmpleado) {
        DocumentoDTO usuario = servicio.byNumEmpleado(numEmpleado);
        return ResponseEntity.ok(usuario);
    }
}