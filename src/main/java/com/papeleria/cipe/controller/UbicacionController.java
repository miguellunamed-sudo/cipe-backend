package com.papeleria.cipe.controller;

import com.papeleria.cipe.model.Ubicacion;
import com.papeleria.cipe.repository.UbicacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ubicaciones")
@CrossOrigin(origins = "*")
public class UbicacionController {

    @Autowired
    private UbicacionRepository ubicacionRepository;

    @GetMapping
    public List<Ubicacion> listar() {
        return ubicacionRepository.findAll(Sort.by(Sort.Direction.ASC, "idUbicacion"));
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Ubicacion ubicacion) {
        if (ubicacionRepository.count() >= 40) {
            return ResponseEntity.badRequest()
                    .body("Límite alcanzado: solo se permiten 10 anaqueles de 4 peldaños (40 ubicaciones).");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(ubicacionRepository.save(ubicacion));
    }
}