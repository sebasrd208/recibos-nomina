package com.example.mybatis.controller;

import java.util.List;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import com.example.mybatis.dto.EmpleadoDTO;
import org.springframework.http.HttpStatus;
import static org.mockito.Mockito.doNothing;
import org.springframework.http.ResponseEntity;
import com.example.mybatis.service.EnvioService;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.mybatis.service.EmpleadoService;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class EmpleadoControllerTest {

    @Mock
    EmpleadoService service;

    @Mock
    EnvioService serviceE;

    @InjectMocks
    EmpleadoController controller;

    @Test
    void mostrar_debeRetornarListaConStatus200(){
        List<EmpleadoDTO> lista = List.of(new EmpleadoDTO());

        when(service.obtenerEmpleados()).thenReturn(lista);

        ResponseEntity<?> respuesta = controller.mostrar();

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(lista, respuesta.getBody());

        verify(service).obtenerEmpleados();

    }

    @Test
    void buscar_debeRetornarEmpleadoConStatus200() {

        String numEmpleado = "12345";
        EmpleadoDTO dto = new EmpleadoDTO();

        when(service.byNumEmpleado(numEmpleado))
                .thenReturn(dto);

        ResponseEntity<?> respuesta = controller.buscar(numEmpleado);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(dto, respuesta.getBody());

        verify(service).byNumEmpleado(numEmpleado);
    }

    @Test
    void guardar_debeRetornarCreatedSiInsertaCorrectamente() {

        EmpleadoDTO dto = new EmpleadoDTO();

        doNothing().when(service).insertarEmpleados(dto);

        ResponseEntity<?> respuesta = controller.guardar(dto);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals("{\"Mensaje\":\"Registro exitoso\"}",
                respuesta.getBody());

        verify(service).insertarEmpleados(dto);
    }

    @Test
    void actualizar_debeRetornarCreatedSiActualizoCorrectamente() {

        EmpleadoDTO dto = new EmpleadoDTO();

        doNothing().when(service).actualizarEmpleados(dto);

        ResponseEntity<?> respuesta = controller.actualizar(dto);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertEquals("{\"Mensaje\":\"Actualización exitoso\"}",
                respuesta.getBody());

        verify(service).actualizarEmpleados(dto);
    }

    @Test
    void enviarCorreo_debeRetornarOkSiSeEnvioCorrectamente() {

        String correo = "sebas@gmail.com";
        String nombre = "12345";

        doNothing()
                .when(serviceE)
                .envioCorreoAdjunto(correo, nombre);

        ResponseEntity<String> respuesta =
                controller.enviarCorreo(correo, nombre);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(
                "Correo enviado correctamente a " + correo,
                respuesta.getBody()
        );

        verify(serviceE).envioCorreoAdjunto(correo, nombre);
    }

}
