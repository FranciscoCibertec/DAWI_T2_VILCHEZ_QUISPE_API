package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.service.impl;

import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.dto.ReservacionDetalleDTO;
import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.dto.ResumenEquipoDTO;
import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.entity.Reservacion;
import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.repository.ReservacionRepository;
import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.service.ReservacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReservacionServiceImpl implements ReservacionService {

    @Autowired
    private ReservacionRepository reservacionRepository;

    @Override
    public List<Reservacion> listarReservaciones() {
        return reservacionRepository.findAll();
    }

    @Override
    public Optional<Reservacion> obtenerReservacion(Integer numReservacion) {
        return reservacionRepository.findById(numReservacion);
    }

    @Override
    public Reservacion agregarReservacion(Reservacion reservacion) throws Exception {
        // Validar que la hora de fin sea posterior a la de inicio
        if (reservacion.getHoraFin().isBefore(reservacion.getHoraInicio()) ||
                reservacion.getHoraFin().equals(reservacion.getHoraInicio())) {
            throw new Exception("La hora de fin debe ser posterior a la hora de inicio");
        }

        // Verificar solapamientos
        List<Reservacion> reservasSolapadas = reservacionRepository.findReservacionesSolapadas(
                reservacion.getEquipo().getCodEquipo(),
                reservacion.getFecha(),
                reservacion.getHoraInicio(),
                reservacion.getHoraFin()
        );

        if (!reservasSolapadas.isEmpty()) {
            throw new Exception("Ya existe una reserva en ese horario para el equipo seleccionado");
        }

        return reservacionRepository.save(reservacion);
    }

    @Override
    public void eliminarReservacion(Integer numReservacion) throws Exception {
        if (!reservacionRepository.existsById(numReservacion)) {
            throw new Exception("La reservación con ID " + numReservacion + " no existe");
        }
        reservacionRepository.deleteById(numReservacion);
    }

    @Override
    public List<ReservacionDetalleDTO> consultarReservacionesPorFiltro(String usuario, Integer codEquipo) {
        List<Reservacion> reservaciones = reservacionRepository.findByUsuarioOrEquipo(usuario, codEquipo);

        // Calcular resumen de horas por equipo
        Map<Integer, Long> totalHorasPorEquipo = reservaciones.stream()
                .collect(Collectors.groupingBy(
                        r -> r.getEquipo().getCodEquipo(),
                        Collectors.summingLong(r -> Duration.between(r.getHoraInicio(), r.getHoraFin()).toHours())
                ));

        // Crear DTOs con información detallada
        return reservaciones.stream()
                .map(r -> new ReservacionDetalleDTO(
                        r.getNumReservacion(),
                        r.getFecha(),
                        r.getHoraInicio(),
                        r.getHoraFin(),
                        r.getUsuario(),
                        r.getEquipo().getCodEquipo(),
                        r.getEquipo().getNomEquipo(),
                        r.getEquipo().getTipoEquipo(),
                        new ResumenEquipoDTO(r.getEquipo().getCodEquipo(),
                                r.getEquipo().getNomEquipo(),
                                totalHorasPorEquipo.get(r.getEquipo().getCodEquipo()))
                ))
                .collect(Collectors.toList());
    }
}
