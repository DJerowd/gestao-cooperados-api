package br.com.cooperativa.gestaocooperados.controller;

import br.com.cooperativa.gestaocooperados.model.Cooperado;
import br.com.cooperativa.gestaocooperados.repository.CooperadoRepository;
import br.com.cooperativa.gestaocooperados.service.CooperadoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cooperados")
public class CooperadoController {

    @Autowired
    private CooperadoService cooperadoService;

    @PostMapping
    public ResponseEntity<Cooperado> createCooperado(@Valid @RequestBody Cooperado cooperado) {
        return ResponseEntity.status(HttpStatus.OK).body(cooperadoService.create(cooperado));
    }

    @GetMapping
    public List<Cooperado> listAllCooperados() {
        return cooperadoService.listAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cooperado> listCooperadoById(@PathVariable Long id) {
        return cooperadoService.listById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cooperado> updateCooperado(@PathVariable Long id, @RequestBody Cooperado cooperado) {
        return cooperadoService.update(id, cooperado)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCooperado(@PathVariable Long id) {
        if (cooperadoService.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}