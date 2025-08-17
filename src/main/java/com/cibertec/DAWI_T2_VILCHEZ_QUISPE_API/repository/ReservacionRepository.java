package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.repository;

import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.entity.Reservacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ReservacionRepository extends JpaRepository<Reservacion, Integer> {

    List<Reservacion> findByUsuario(String usuario);
    List<Reservacion> findByEquipoCodEquipo(Integer codEquipo);
    List<Reservacion> findByFecha(LocalDate fecha);

    @Query("SELECT r FROM Reservacion r WHERE r.equipo.codEquipo = :codEquipo " +
            "AND r.fecha = :fecha " +
            "AND ((r.horaInicio <= :horaInicio AND r.horaFin > :horaInicio) " +
            "OR (r.horaInicio < :horaFin AND r.horaFin >= :horaFin) " +
            "OR (r.horaInicio >= :horaInicio AND r.horaFin <= :horaFin))")
    List<Reservacion> findReservacionesSolapadas(
            @Param("codEquipo") Integer codEquipo,
            @Param("fecha") LocalDate fecha,
            @Param("horaInicio") LocalTime horaInicio,
            @Param("horaFin") LocalTime horaFin
    );

    @Query("SELECT r FROM Reservacion r WHERE " +
            "(:usuario IS NULL OR r.usuario = :usuario) AND " +
            "(:codEquipo IS NULL OR r.equipo.codEquipo = :codEquipo)")
    List<Reservacion> findByUsuarioOrEquipo(
            @Param("usuario") String usuario,
            @Param("codEquipo") Integer codEquipo
    );
}