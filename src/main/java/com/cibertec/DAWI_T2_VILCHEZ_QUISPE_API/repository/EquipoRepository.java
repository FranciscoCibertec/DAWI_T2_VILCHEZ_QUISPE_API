package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.repository;

import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.entity.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipoRepository  extends JpaRepository<Equipo, Integer> {
    List<Equipo> findByEstado(String estado);
    List<Equipo> findByTipoEquipo(String tipoEquipo);
}