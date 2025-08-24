package com.example.creditstats.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "solicitud")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class SolicitudPrestamoEntity {

    @Id
    @Column(name = "id_solicitud", unique = true, nullable = false, length = 45)
    private Integer idSolicitud;

    @Column(name = "monto", nullable = false)
    private Integer monto;

    @Column(name = "plazo", nullable = false, length = 45)
    private String plazo;

    @Column(name = "email", nullable = false, length = 45)
    private String email;

    @Column(name = "id_estado", nullable = false, length = 45)
    private String idEstado;

    @Column(name = "id_tipo_prestamo", nullable = false, length = 45)
    private String idTipoPrestamo;
}
