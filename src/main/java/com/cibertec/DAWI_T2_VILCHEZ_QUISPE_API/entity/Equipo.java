package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import java.util.List;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "equipo")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_equipo")
    private Integer codEquipo;

    @Column(name = "nom_equipo", nullable = false, length = 100)
    @NotBlank(message = "El nombre del equipo es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String nomEquipo;

    @Column(name = "tipo_equipo", nullable = false, length = 50)
    @NotBlank(message = "El tipo de equipo es obligatorio")
    @Size(max = 50, message = "El tipo no puede exceder 50 caracteres")
    private String tipoEquipo;

    @Column(name = "estado", nullable = false, length = 20)
    @NotBlank(message = "El estado es obligatorio")
    private String estado = "DISPONIBLE";

    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Reservacion> reservaciones;
   }
