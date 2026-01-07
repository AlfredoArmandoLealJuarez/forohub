package com.alura.forohub.dto;

import com.alura.forohub.model.EstadoTopico;

import java.time.LocalDateTime;

public record DatosRespuestaTopico(
        Long id,
        String titulo,
        String mensaje,
        String curso,
        LocalDateTime fechaCreacion,
        EstadoTopico estado
) {}
