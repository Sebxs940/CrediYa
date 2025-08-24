package com.example.creditstats.controller;

import com.example.creditstats.entity.SolicitudPrestamoEntity;
import com.example.creditstats.facade.CrediYaFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/solicitud")
@RequiredArgsConstructor
public class SolicitudPrestamoController {

    private final CrediYaFacade crediYaFacade; // ✅ inyección de dependencia

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody SolicitudPrestamoEntity prestamo){
        crediYaFacade.create(prestamo); // ahora no es estático
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<SolicitudPrestamoEntity>> getSolicitudPrestamo(){
        return ResponseEntity.ok(crediYaFacade.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudPrestamoEntity> getSolicitudPrestamoById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(crediYaFacade.getById(id).orElse(null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@RequestBody SolicitudPrestamoEntity prestamo, @PathVariable("id") Integer id){
        crediYaFacade.update(prestamo, id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        crediYaFacade.delete(id);
        return ResponseEntity.ok().build();
    }
}
