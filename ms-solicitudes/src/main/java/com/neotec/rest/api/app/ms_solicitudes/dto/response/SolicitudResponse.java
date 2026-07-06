package com.neotec.rest.api.app.ms_solicitudes.dto.response;

import com.neotec.rest.api.app.ms_solicitudes.model.EstadoSolicitud;
import com.neotec.rest.api.app.ms_solicitudes.model.Prioridad;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudResponse {

    private Long id;
    private String titulo;
    private String descripcion;
    private LocalDate fechaRegistro;
    private EstadoSolicitud estado;
    private Prioridad prioridad;
    private ClienteResponse cliente;
    private TecnicoResponse tecnico;

}