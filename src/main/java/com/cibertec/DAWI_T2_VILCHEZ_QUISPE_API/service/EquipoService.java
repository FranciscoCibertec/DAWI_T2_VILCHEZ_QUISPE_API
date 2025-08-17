package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.service;

import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.entity.Equipo;

import java.util.List;
import java.util.Optional;

public interface EquipoService {
    List<Equipo> listarEquipos();
    Optional<Equipo> obtenerEquipo(Integer codEquipo);
    List<Equipo> listarEquiposPorEstado(String estado);
    List<Equipo> listarEquiposPorTipo(String tipo);
}
