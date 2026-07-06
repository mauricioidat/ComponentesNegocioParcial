package com.neotec.rest.api.app.ms_solicitudes.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Solicitud {

    private Long idSolicitud;
    private String titulo;
    private String descripcion;
    private LocalDate fechaRegistro;
    private EstadoSolicitud estado;
    private Prioridad prioridad;
    private Cliente cliente;
    private Tecnico tecnico;

}