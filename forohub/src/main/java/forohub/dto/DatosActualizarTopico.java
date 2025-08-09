package com.forohub.foro_api.dto;

import jakarta.validation.constraints.NotNull;

public record DatosActualizarTopico(
        @NotNull(message = "El ID del tópico es obligatorio")
        Long id,
        String titulo,
        String mensaje,
        String status
) {}
