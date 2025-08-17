package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.dto;

public class ResumenEquipoDTO {
    private Integer codEquipo;
    private String nomEquipo;
    private Long totalHorasReservadas;

    // Constructores
    public ResumenEquipoDTO() {}

    public ResumenEquipoDTO(Integer codEquipo, String nomEquipo, Long totalHorasReservadas) {
        this.codEquipo = codEquipo;
        this.nomEquipo = nomEquipo;
        this.totalHorasReservadas = totalHorasReservadas;
    }

    // Getters y Setters
    public Integer getCodEquipo() { return codEquipo; }
    public void setCodEquipo(Integer codEquipo) { this.codEquipo = codEquipo; }

    public String getNomEquipo() { return nomEquipo; }
    public void setNomEquipo(String nomEquipo) { this.nomEquipo = nomEquipo; }

    public Long getTotalHorasReservadas() { return totalHorasReservadas; }
    public void setTotalHorasReservadas(Long totalHorasReservadas) { this.totalHorasReservadas = totalHorasReservadas; }
}
