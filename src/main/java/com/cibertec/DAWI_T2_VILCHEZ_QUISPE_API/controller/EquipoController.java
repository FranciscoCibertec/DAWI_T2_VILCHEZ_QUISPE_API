package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.controller;

import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.entity.Equipo;
import com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.service.EquipoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/equipos")
@CrossOrigin(origins = "*")
public class EquipoController {

    @Autowired
    private EquipoService equipoService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> listarEquipos() {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Equipo> equipos = equipoService.listarEquipos();
            response.put("success", true);
            response.put("message", "Equipos obtenidos correctamente");
            response.put("data", equipos);
            response.put("total", equipos.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error al obtener los equipos: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> obtenerEquipo(@PathVariable Integer id) {
        Map<String, Object> response = new HashMap<>();
        try {
            Optional<Equipo> equipo = equipoService.obtenerEquipo(id);
            if (equipo.isPresent()) {
                response.put("success", true);
                response.put("message", "Equipo encontrado");
                response.put("data", equipo.get());
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Equipo no encontrado con ID: " + id);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error al obtener el equipo: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<Map<String, Object>> listarEquiposPorEstado(@PathVariable String estado) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Equipo> equipos = equipoService.listarEquiposPorEstado(estado.toUpperCase());
            response.put("success", true);
            response.put("message", "Equipos filtrados por estado: " + estado);
            response.put("data", equipos);
            response.put("total", equipos.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error al filtrar equipos: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<Map<String, Object>> listarEquiposPorTipo(@PathVariable String tipo) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Equipo> equipos = equipoService.listarEquiposPorTipo(tipo.toUpperCase());
            response.put("success", true);
            response.put("message", "Equipos filtrados por tipo: " + tipo);
            response.put("data", equipos);
            response.put("total", equipos.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error al filtrar equipos: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
