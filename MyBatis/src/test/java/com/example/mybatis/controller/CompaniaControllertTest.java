package com.example.mybatis.controller;

import java.util.List;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import com.example.mybatis.dto.CompaniaDTO;
import org.springframework.http.HttpStatus;
import static org.mockito.Mockito.doNothing;
import org.springframework.http.ResponseEntity;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.mybatis.service.CompaniaService;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class CompaniaControllertTest {

    @Mock
    CompaniaService servicio;

    @InjectMocks
    CompaniaController controller;

    @Test
    void mostrarCompanias_debeRetornarListaConStatus200() {

        List<CompaniaDTO> lista = List.of(new CompaniaDTO());
        when(servicio.obtenerCompanias()).thenReturn(lista);

        ResponseEntity<?> respuesta = controller.mostrarCompanias();

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(lista, respuesta.getBody());

        verify(servicio).obtenerCompanias();
    }

    @Test
    void guardar_debeRetornarCreatedSiInsertaCorrectamente() {

        CompaniaDTO dto = new CompaniaDTO();

        doNothing().when(servicio).insertarCompania(dto);

        ResponseEntity<?> respuesta = controller.guardar(dto);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals(
                "{\"Mensaje\":\"Registro exitoso\"}",
                respuesta.getBody()
        );

        verify(servicio).insertarCompania(dto);
    }

    @Test
    void mostrarEmpresa_debeRetornarCompaniaConStatus200() {

        String numEmpleado = "12345";
        CompaniaDTO dto = new CompaniaDTO();

        when(servicio.obtenerEmpleados(numEmpleado))
                .thenReturn(dto);

        ResponseEntity<?> respuesta = controller.mostrarEmpresa(numEmpleado);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(dto, respuesta.getBody());

        verify(servicio).obtenerEmpleados(numEmpleado);
    }
}
