package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.service.impl;

import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.entity.Equipo;
import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.repository.EquipoRepository;
import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.service.EquipoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipoServiceImpl implements EquipoService {

    @Autowired
    private EquipoRepository equipoRepository;

    @Override
    public List<Equipo> listarEquipos() {
        return equipoRepository.findAll();
    }

    @Override
    public Optional<Equipo> obtenerEquipo(Integer codEquipo) {
        return equipoRepository.findById(codEquipo);
    }

    @Override
    public List<Equipo> listarEquiposPorEstado(String estado) {
        return equipoRepository.findByEstado(estado);
    }

    @Override
    public List<Equipo> listarEquiposPorTipo(String tipo) {
        return equipoRepository.findByTipoEquipo(tipo);
    }
}
