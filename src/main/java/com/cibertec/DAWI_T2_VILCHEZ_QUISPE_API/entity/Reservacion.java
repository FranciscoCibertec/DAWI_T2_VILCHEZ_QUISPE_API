package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "reservacion")
public class Reservacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "num_reservacion")
    private Integer numReservacion;

    @Column(name = "fecha", nullable = false)
    @NotNull(message = "La fecha es obligatoria")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;

    @Column(name = "hora_inicio", nullable = false)
    @NotNull(message = "La hora de inicio es obligatoria")
    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime horaInicio;

    @Column(name = "hora_fin", nullable = false)
    @NotNull(message = "La hora de fin es obligatoria")
    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime horaFin;

    @Column(name = "usuario", nullable = false, length = 100)
    @NotBlank(message = "El usuario es obligatorio")
    @Size(max = 100, message = "El usuario no puede exceder 100 caracteres")
    private String usuario;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cod_equipo", nullable = false)
    @NotNull(message = "El equipo es obligatorio")
    private Equipo equipo;


}
