package br.com.cooperativa.gestaocooperados.controller;

import br.com.cooperativa.gestaocooperados.model.Propriedade;
import br.com.cooperativa.gestaocooperados.service.PropriedadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cooperados/{cooperadoId}/propriedades")
public class PropriedadeController {

    @Autowired
    private PropriedadeService propriedadeService;

    @PostMapping
    public ResponseEntity<Propriedade> createPropriedade(
            @PathVariable Long cooperadoId,
            @RequestBody Propriedade propriedade) {
        return propriedadeService.create(cooperadoId, propriedade)
                .map(propriedadeSalva -> new ResponseEntity<>(propriedadeSalva, HttpStatus.CREATED))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Propriedade>> listAllPropriedades(@PathVariable Long cooperadoId) {
        List<Propriedade> propriedades = propriedadeService.listAll(cooperadoId);
        return ResponseEntity.ok(propriedades);
    }

    @GetMapping("/{propriedadeId}")
    public ResponseEntity<Propriedade> listPropriedadeById(
            @PathVariable Long cooperadoId,
            @PathVariable Long propriedadeId) {
        return propriedadeService.listById(cooperadoId, propriedadeId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{propriedadeId}")
    public ResponseEntity<Propriedade> updatePropriedade(
            @PathVariable Long cooperadoId,
            @PathVariable Long propriedadeId,
            @RequestBody Propriedade propriedade) {
        return propriedadeService.update(cooperadoId, propriedadeId, propriedade)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{propriedadeId}")
    public ResponseEntity<Void> deletePropriedade(
            @PathVariable Long cooperadoId,
            @PathVariable Long propriedadeId) {
        if (propriedadeService.delete(cooperadoId, propriedadeId)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
