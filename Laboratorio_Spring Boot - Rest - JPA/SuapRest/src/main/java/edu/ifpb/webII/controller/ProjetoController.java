package edu.ifpb.webII.controller;

import edu.ifpb.webII.model.Projeto;
import edu.ifpb.webII.repository.ProjetoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projetos")
public class ProjetoController {

    private final ProjetoRepository repository;

    public ProjetoController(ProjetoRepository repository) { this.repository = repository; }

    @GetMapping
    public List<Projeto> listarTodos() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Projeto> buscarPorId(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Projeto criar(@RequestBody Projeto projeto) { return repository.save(projeto); }

    @PutMapping("/{id}")
    public ResponseEntity<Projeto> atualizar(@PathVariable Long id, @RequestBody Projeto atualizado) {
        return repository.findById(id).map(existente -> {
            atualizado.setCodigo(existente.getCodigo());
            return ResponseEntity.ok(repository.save(atualizado));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}