package com.neotec.rest.api.app.ms_solicitudes.dto.request;

import com.neotec.rest.api.app.ms_solicitudes.model.EstadoSolicitud;
import com.neotec.rest.api.app.ms_solicitudes.model.Prioridad;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudRequest {

    @NotBlank(message = "El título es obligatorio")
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotNull(message = "Debe indicar la prioridad")
    private Prioridad prioridad;

    @Valid
    @NotNull(message = "Debe registrar un cliente")
    private ClienteRequest cliente;

    @Valid
    @NotNull(message = "Debe asignar un técnico")
    private TecnicoRequest tecnico;

}