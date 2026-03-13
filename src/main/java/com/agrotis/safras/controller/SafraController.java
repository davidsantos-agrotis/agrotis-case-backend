package com.agrotis.safras.controller;

import com.agrotis.safras.domain.Safra;
import com.agrotis.safras.service.SafraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.List;

@RestController
@RequestMapping("/api/safras")
public class SafraController {

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    private final SafraService safraService;

    public SafraController(SafraService safraService) {
        this.safraService = safraService;
    }

    @GetMapping
    public ResponseEntity<List<Safra>> listAll() {
        return ResponseEntity.ok(safraService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Safra> findById(@PathVariable Long id) {
        return ResponseEntity.ok(safraService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Safra> create(@RequestBody SafraRequest request) throws Exception {
        Safra safra = request.toEntity();
        Safra created = safraService.create(safra);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Safra> update(@PathVariable Long id, @RequestBody SafraRequest request) {
        Safra safra = request.toEntity();
        return ResponseEntity.ok(safraService.update(id, safra));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        safraService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filtrar")
    public ResponseEntity<String> filtrarPorData(@RequestParam String data) throws Exception {
        java.util.Date parsed = dateFormat.parse(data);
        return ResponseEntity.ok("Filtro por data aplicado para: " + parsed);
    }
}
