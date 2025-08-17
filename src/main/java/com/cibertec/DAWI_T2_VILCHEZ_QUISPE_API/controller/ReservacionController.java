package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.controller;

import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.dto.ReservacionDetalleDTO;
import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.entity.Reservacion;
import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.service.ReservacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/reservaciones")
@CrossOrigin(origins = "*")
public class ReservacionController {

    @Autowired
    private ReservacionService reservacionService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> listarReservaciones() {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Reservacion> reservaciones = reservacionService.listarReservaciones();
            response.put("success", true);
            response.put("message", "Reservaciones obtenidas correctamente");
            response.put("data", reservaciones);
            response.put("total", reservaciones.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error al obtener las reservaciones: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> obtenerReservacion(@PathVariable Integer id) {
        Map<String, Object> response = new HashMap<>();
        try {
            Optional<Reservacion> reservacion = reservacionService.obtenerReservacion(id);
            if (reservacion.isPresent()) {
                response.put("success", true);
                response.put("message", "Reservación encontrada");
                response.put("data", reservacion.get());
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Reservación no encontrada con ID: " + id);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error al obtener la reservación: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> agregarReservacion(
            @Valid @RequestBody Reservacion reservacion, BindingResult bindingResult) {
        Map<String, Object> response = new HashMap<>();

        if (bindingResult.hasErrors()) {
            response.put("success", false);
            response.put("message", "Datos de entrada inválidos");
            response.put("errors", bindingResult.getAllErrors());
            return ResponseEntity.badRequest().body(response);
        }

        try {
            Reservacion nuevaReservacion = reservacionService.agregarReservacion(reservacion);
            response.put("success", true);
            response.put("message", "Reservación creada exitosamente");
            response.put("data", nuevaReservacion);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> eliminarReservacion(@PathVariable Integer id) {
        Map<String, Object> response = new HashMap<>();
        try {
            reservacionService.eliminarReservacion(id);
            response.put("success", true);
            response.put("message", "Reservación eliminada exitosamente");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @GetMapping("/consulta")
    public ResponseEntity<Map<String, Object>> consultarReservaciones(
            @RequestParam(required = false) String usuario,
            @RequestParam(required = false) Integer codEquipo) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<ReservacionDetalleDTO> reservaciones =
                    reservacionService.consultarReservacionesPorFiltro(usuario, codEquipo);

            response.put("success", true);
            response.put("message", "Consulta realizada correctamente");
            response.put("data", reservaciones);
            response.put("total", reservaciones.size());
            response.put("filtros", Map.of(
                    "usuario", usuario != null ? usuario : "todos",
                    "codEquipo", codEquipo != null ? codEquipo : "todos"
            ));

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error en la consulta: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
