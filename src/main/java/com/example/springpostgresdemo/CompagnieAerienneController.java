package com.example.springpostgresdemo;

import javax.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/compagnies")
public class CompagnieAerienneController {
    private final CompagnieAerienneRepository repository;

    public CompagnieAerienneController(CompagnieAerienneRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<CompagnieAerienne> all() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompagnieAerienne> one(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CompagnieAerienne> create(@Valid @RequestBody CompagnieAerienne input) {
        CompagnieAerienne saved = repository.save(input);
        return ResponseEntity.created(URI.create("/api/compagnies/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompagnieAerienne> update(@PathVariable Long id, @Valid @RequestBody CompagnieAerienne input) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setNom(input.getNom());
                    existing.setCode(input.getCode());
                    existing.setPays(input.getPays());
                    existing.setActif(input.isActif());
                    CompagnieAerienne saved = repository.save(existing);
                    return ResponseEntity.ok(saved);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/fonctionnalites")
    public List<String> fonctionnalites() {
        return Arrays.asList(
                "Gestion des compagnies",
                "Gestion des vols",
                "Gestion des avions",
                "Gestion des destinations",
                "Réservations et billets"
        );
    }
}
