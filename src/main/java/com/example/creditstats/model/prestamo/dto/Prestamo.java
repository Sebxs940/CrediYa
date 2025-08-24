package com.example.creditstats.model.prestamo.dto;

import lombok.Data;

@Data
public class Prestamo {

    private Integer idSolicitud;
    private Integer monto;
    private String plazo;
    private String email;
    private String idEstado;
    private String idTipoPrestamo;
}
