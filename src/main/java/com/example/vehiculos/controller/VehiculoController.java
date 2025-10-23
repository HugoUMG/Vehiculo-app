package com.example.vehiculos.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.vehiculos.entity.Vehiculo;
import com.example.vehiculos.repository.VehiculoRepository;

@RestController
@RequestMapping("/api/vehiculos")
@CrossOrigin(origins = "*")
public class VehiculoController {

    @Autowired
    private VehiculoRepository repository;

    @PostMapping
    public ResponseEntity<Vehiculo> agregarVehiculo(@RequestBody Vehiculo vehiculo) {
        Vehiculo nuevo = repository.save(vehiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

@PutMapping("/{placa}")
public ResponseEntity<?> actualizarVehiculo(@PathVariable("placa") String placa, @RequestBody Vehiculo nuevo) {
    Vehiculo existente = repository.findByPlaca(placa);
    if (existente == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("Vehículo con placa " + placa + " no encontrado");
    }
    existente.setModelo(nuevo.getModelo());
    existente.setColor(nuevo.getColor());
    existente.setPuertas(nuevo.getPuertas());
    Vehiculo actualizado = repository.save(existente);
    return ResponseEntity.ok(actualizado);
}


    @GetMapping
    public List<Vehiculo> obtenerTodos() {
        return repository.findAll();
    }
}
