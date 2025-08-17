package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Setter
@Getter
public class ReservacionDetalleDTO {
    // Getters y Setters
    private Integer numReservacion;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;

    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime horaInicio;

    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime horaFin;

    private String usuario;
    private Integer codEquipo;
    private String nomEquipo;
    private String tipoEquipo;
    private ResumenEquipoDTO resumen;

    // Constructores
    public ReservacionDetalleDTO() {}

    public ReservacionDetalleDTO(Integer numReservacion, LocalDate fecha, LocalTime horaInicio,
                                 LocalTime horaFin, String usuario, Integer codEquipo,
                                 String nomEquipo, String tipoEquipo, ResumenEquipoDTO resumen) {
        this.numReservacion = numReservacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.usuario = usuario;
        this.codEquipo = codEquipo;
        this.nomEquipo = nomEquipo;
        this.tipoEquipo = tipoEquipo;
        this.resumen = resumen;
    }

}
