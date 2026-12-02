package com.dt2.gtavi.Controller;

import com.dt2.gtavi.Entities.Missao;
import com.dt2.gtavi.Repository.MissaoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/missoes")
@CrossOrigin(origins = "*")
public class MissaoController {

    private final MissaoRepository repository;

    public MissaoController(MissaoRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<String> criarMissao(@RequestBody Missao missao) {
        try {
            repository.save(missao);
            return ResponseEntity.ok("Salvo com sucesso!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Dados incorretos!");
        }
    }

    // READ (todos)
    @GetMapping
    public List<Missao> mostrar() {
        return repository.findAll();
    }

    // READ (por ID)
    @GetMapping("/{id}")
    public ResponseEntity<Missao> buscarPorId(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<String> atualizar(@PathVariable Integer id, @RequestBody Missao missaoAtualizada) {
        return repository.findById(id)
                .map(missao -> {
                    missao.setTitulo(missaoAtualizada.getTitulo());
                    missao.setDescricao(missaoAtualizada.getDescricao());
                    missao.setRecompensa(missaoAtualizada.getRecompensa());
                    missao.setDificuldade(missaoAtualizada.getDificuldade());
                    repository.save(missao);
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