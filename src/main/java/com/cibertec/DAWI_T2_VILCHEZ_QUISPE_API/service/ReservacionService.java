package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.service;

import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.dto.ReservacionDetalleDTO;
import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.entity.Reservacion;

import java.util.List;
import java.util.Optional;

public interface ReservacionService {
    List<Reservacion> listarReservaciones();
    Optional<Reservacion> obtenerReservacion(Integer numReservacion);
    Reservacion agregarReservacion(Reservacion reservacion) throws Exception;
    void eliminarReservacion(Integer numReservacion) throws Exception;
    List<ReservacionDetalleDTO> consultarReservacionesPorFiltro(String usuario, Integer codEquipo);
}
