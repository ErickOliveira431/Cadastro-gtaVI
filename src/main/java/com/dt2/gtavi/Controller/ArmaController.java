package com.dt2.gtavi.Controller;

import com.dt2.gtavi.Entities.Arma;
import com.dt2.gtavi.Repository.ArmaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/armas")
@CrossOrigin(origins = "*")
public class ArmaController {

    private final ArmaRepository repository;

    public ArmaController(ArmaRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<String> criarArma(@RequestBody Arma arma) {
        try {
            repository.save(arma);
            return ResponseEntity.ok("Salvo com sucesso!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Dados incorretos!");
        }
    }

    // READ (todos)
    @GetMapping
    public List<Arma> mostrar() {
        return repository.findAll();
    }

    // READ (por ID)
    @GetMapping("/{id}")
    public ResponseEntity<Arma> buscarPorId(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<String> atualizar(@PathVariable Integer id, @RequestBody Arma armaAtualizada) {
        return repository.findById(id)
                .map(arma -> {
                    // Ajuste os getters/setters conforme os atributos da sua classe Arma
                    arma.setNome(armaAtualizada.getNome());
                    arma.setTipo(armaAtualizada.getTipo());
                    arma.setDano(armaAtualizada.getDano());
                    repository.save(arma);
                    return ResponseEntity.ok("Atualizado com sucesso!");
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable Integer id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.ok("Excluído com sucesso!");
    }
}