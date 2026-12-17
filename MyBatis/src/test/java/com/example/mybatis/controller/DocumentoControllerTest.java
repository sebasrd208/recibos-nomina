package com.example.mybatis.controller;

import java.util.List;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import org.springframework.http.HttpStatus;
import static org.mockito.Mockito.doNothing;
import com.example.mybatis.dto.DocumentoDTO;
import org.springframework.http.ResponseEntity;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import com.example.mybatis.service.DocumentoService;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class DocumentoControllerTest {

    @Mock
    DocumentoService service;

    @InjectMocks
    DocumentoController controller;

    @Test
    void mostrarDocumentos_debeRetornarListaConStatus200(){
        List<DocumentoDTO> lista = List.of(new DocumentoDTO());

        when(service.obtenerDocumentos()).thenReturn(lista);

        ResponseEntity<?> respuesta = controller.mostrarDocumentos();

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(lista, respuesta.getBody());

        verify(service).obtenerDocumentos();

    }

    @Test
    void mostrarStatus_debeRetornarListaConStatus200() {

        List<DocumentoDTO> lista = List.of(new DocumentoDTO());
        when(service.obtenerStatus()).thenReturn(lista);
        ResponseEntity<?> respuesta = controller.mostrarStatus();

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(lista, respuesta.getBody());

        verify(service).obtenerStatus();
    }

    @Test
    void mostrarStatusUno_debeRetornarListaConStatus200() {

        List<DocumentoDTO> lista = List.of(new DocumentoDTO());
        when(service.obtenerStatusUno()).thenReturn(lista);

        ResponseEntity<?> respuesta = controller.mostrarStatusUno();

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(lista, respuesta.getBody());

        verify(service).obtenerStatusUno();
    }

    @Test
    void mostrarStatusDos_debeRetornarListaConStatus200() {

        List<DocumentoDTO> lista = List.of(new DocumentoDTO());
        when(service.obtenerStatusDos()).thenReturn(lista);

        ResponseEntity<?> respuesta = controller.mostrarStatusDos();

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(lista, respuesta.getBody());

        verify(service).obtenerStatusDos();
    }

    @Test
    void guardar_debeRetornarCreatedSiInsertaCorrectamente() {

        DocumentoDTO dto = new DocumentoDTO();

        doNothing().when(service).insertarDocumenctos(dto);

        ResponseEntity<?> respuesta = controller.guardar(dto);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals("{\"Mensaje\":\"Registro exitoso\"}",
                respuesta.getBody());

        verify(service).insertarDocumenctos(dto);
    }

    @Test
    void buscar_debeRetornarCompaniaConStatus200() {

        String numEmpleado = "12345";
        DocumentoDTO dto = new DocumentoDTO();

        when(service.byNumEmpleado(numEmpleado))
                .thenReturn(dto);

        ResponseEntity<?> respuesta = controller.buscar(numEmpleado);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(dto, respuesta.getBody());

        verify(service).byNumEmpleado(numEmpleado);
    }

}
