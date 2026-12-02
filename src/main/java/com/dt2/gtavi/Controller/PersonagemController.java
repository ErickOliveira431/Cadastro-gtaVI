package com.dt2.gtavi.Controller;

import com.dt2.gtavi.Entities.Personagem;
import com.dt2.gtavi.Repository.PersonagemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personagens")
@CrossOrigin(origins = "*")
public class PersonagemController {

    private final PersonagemRepository repository;

    public PersonagemController(PersonagemRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<String> criarPersonagem(@RequestBody Personagem personagem) {
        try {
            repository.save(personagem);
            return ResponseEntity.ok("Salvo com sucesso!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Dados incorretos!");
        }
    }

    // READ (todos)
    @GetMapping
    public List<Personagem> mostrar() {
        return repository.findAll();
    }

    // READ (por ID)
    @GetMapping("/{id}")
    public ResponseEntity<Personagem> buscarPorId(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<String> atualizar(@PathVariable Integer id, @RequestBody Personagem personagemAtualizado) {
        return repository.findById(id)
                .map(personagem -> {
                    // Ajuste os getters/setters conforme os atributos da sua classe Personagem
                    personagem.setNome(personagemAtualizado.getNome());
                    personagem.setIdade(personagemAtualizado.getIdade());
                    personagem.setCidade(personagemAtualizado.getCidade());
                    repository.save(personagem);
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