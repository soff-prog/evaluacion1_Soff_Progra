package com.itsqmet.evaluacion1soffp.controller;

import com.itsqmet.evaluacion1soffp.model.Vehiculo;
import com.itsqmet.evaluacion1soffp.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehiculos")
@CrossOrigin("*")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @GetMapping
    public ResponseEntity<List<Vehiculo>> obtenerTodos() {
        List<Vehiculo> vehiculos = vehiculoService.obtenerTodo();
        return ResponseEntity.ok(vehiculos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return vehiculoService.buscarPorId(id).map(vehiculo -> ResponseEntity.ok((Object) vehiculo))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error",
                                "Vehículo con id " + id + " no encontrado")));
    }

    @PostMapping
    public ResponseEntity<?> crear(
            @Valid
            @RequestBody Vehiculo vehiculo,
            BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            result.getFieldErrors().forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }
        Vehiculo nuevo = vehiculoService.crearVehiculo(vehiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Vehiculo vehiculo,
            BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            result.getFieldErrors().forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }

        return vehiculoService.actualizar(id, vehiculo)
                .map(actualizado -> ResponseEntity.ok((Object) actualizado))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error",
                                "Vehículo con id " + id + " no encontrado")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {

        if (vehiculoService.eliminar(id)) {
            return ResponseEntity.ok(
                    Map.of("mensaje",
                            "Vehículo eliminado correctamente"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error",
                        "Vehículo con id " + id + " no encontrado"));
    }

   //
    @GetMapping("/categoria")
    public ResponseEntity<List<Vehiculo>> buscarPorCategoriaYDisponibles(
            @RequestParam String categoria,
            @RequestParam Integer unidades) {

        List<Vehiculo> vehiculos =
                vehiculoService.buscarPorCategoriaYDisponibles(
                        categoria,
                        unidades);

        return ResponseEntity.ok(vehiculos);
    }


    @GetMapping("/precio")
    public ResponseEntity<List<Vehiculo>> buscarPorRangoPrecio(
            @RequestParam Double minimo,
            @RequestParam Double maximo) {

        List<Vehiculo> vehiculos =
                vehiculoService.buscarPorRangoPrecio(minimo, maximo);

        return ResponseEntity.ok(vehiculos);
    }

    @GetMapping("/modelo")
    public ResponseEntity<List<Vehiculo>> buscarPorModelo(
            @RequestParam String modelo) {

        List<Vehiculo> vehiculos =
                vehiculoService.buscarPorModelo(modelo);

        return ResponseEntity.ok(vehiculos);
    }
}