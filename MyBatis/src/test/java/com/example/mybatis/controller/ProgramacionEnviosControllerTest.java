package com.example.mybatis.controller;

import org.mockito.Mock;
import java.util.Locale;
import org.mockito.InjectMocks;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.verify;
import java.time.format.DateTimeFormatter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.example.mybatis.dto.ProgramarEnvioDTO;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import com.example.mybatis.service.EnvioRecibosProgramador;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ProgramacionEnviosControllerTest {

    @Mock
    EnvioRecibosProgramador recibosProgramador;

    @InjectMocks
    ProgramacionEnviosController controller;

    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss a", Locale.US);

    @Test
    void programarEnvio_debeRetornarOkSiProgramaCorrectamente() {

        ProgramarEnvioDTO dto = new ProgramarEnvioDTO();
        dto.setNumEmpleado("12345");
        dto.setFechaHora(LocalDateTime.of(2026, 11, 10, 15, 30, 0));

        String fechaFormateada = dto.getFechaHora().format(formatter);

        ResponseEntity<?> respuesta = controller.programarEnvio(dto);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(
                "Envío programado correctamente para " + fechaFormateada,
                respuesta.getBody()
        );

        verify(recibosProgramador).programarEnvio(
                dto.getNumEmpleado(),
                dto.getFechaHora()
        );
    }

    @Test
    void programarEnvioMasivo_debeRetornarOkSiProgramaCorrectamente() {

        LocalDateTime fechaHora =
                LocalDateTime.of(2026, 11, 10, 15, 30, 0);

        String fechaFormateada = fechaHora.format(formatter);

        ResponseEntity<String> respuesta =
                controller.programarEnvioMasivo(fechaHora);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(
                "Envío masivo programado correctamente para " + fechaFormateada,
                respuesta.getBody()
        );

        verify(recibosProgramador).programarEnvioMasivo(fechaHora);
    }

}
