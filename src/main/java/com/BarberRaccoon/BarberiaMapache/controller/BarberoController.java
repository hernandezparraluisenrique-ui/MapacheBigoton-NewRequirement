package com.BarberRaccoon.BarberiaMapache.controller;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BarberRaccoon.BarberiaMapache.model.Barbero;
import com.BarberRaccoon.BarberiaMapache.repository.BarberoRepository;


@CrossOrigin(origins = {"http://localhost:8080", "http://localhost:5050"})
@RestController
@RequestMapping("/barbero")
public class BarberoController {

    @Autowired
    private BarberoRepository barberoRepository;

    @GetMapping
    public ResponseEntity<List<Barbero>> getAllBarberos() {
        List<Barbero> barberos = new ArrayList<>();
        barberoRepository.findAll().forEach(barberos::add);
        return ResponseEntity.ok(barberos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Barbero> getBarberoById(@PathVariable Long id) {
        Optional<Barbero> barbero = barberoRepository.findById(id);
        return barbero.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Barbero> createBarbero(@RequestBody Barbero barbero) {
        try {
            Barbero nuevoBarbero = barberoRepository.save(barbero);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoBarbero);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Barbero> updateBarbero(@PathVariable Long id, @RequestBody Barbero barberoActualizado) {
        Optional<Barbero> barberoExistente = barberoRepository.findById(id);
        
        if (barberoExistente.isPresent()) {
            Barbero barbero = barberoExistente.get();
            barbero.setNombre(barberoActualizado.getNombre());
            
            Barbero barberoGuardado = barberoRepository.save(barbero);
            return ResponseEntity.ok(barberoGuardado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBarbero(@PathVariable Long id) {
        try {
            if (barberoRepository.existsById(id)) {
                barberoRepository.deleteById(id);
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}