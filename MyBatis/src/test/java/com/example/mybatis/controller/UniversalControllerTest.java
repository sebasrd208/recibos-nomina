package com.example.mybatis.controller;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.verify;
import org.springframework.http.HttpStatus;
import com.example.mybatis.dto.UniversalDTO;
import static org.mockito.Mockito.doNothing;
import org.springframework.http.ResponseEntity;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.mybatis.service.UniversalService;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class UniversalControllerTest {

    @Mock
    UniversalService service;

    @InjectMocks
    UniversalController controller;

    @Test
    void guardar_debeRetornarCreatedSiInsertaCorrectamente() {

        UniversalDTO dto = new UniversalDTO();

        doNothing().when(service).insertar(dto);

        ResponseEntity<?> respuesta = controller.guardar(dto);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals(
                "{\"Mensaje\":\"Registro exitoso\"}",
                respuesta.getBody()
        );

        verify(service).insertar(dto);
    }

    @Test
    void eliminar_debeRetornarCreatedSiSeEliminoCorrectamente() {
        String numEmpleado = "10055148";

        doNothing().when(service).borradoUniversal(numEmpleado);

        ResponseEntity<?> respuesta = controller.borradoUniversal(numEmpleado);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals(
                "{\"Mensaje\":\"Borrado exitoso\"}",
                respuesta.getBody()
        );

        verify(service).borradoUniversal(numEmpleado);
    }
}
