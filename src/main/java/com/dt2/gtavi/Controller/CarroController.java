package com.dt2.gtavi.Controller;

import com.dt2.gtavi.Entities.Carro;
import com.dt2.gtavi.Repository.CarroRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@CrossOrigin(origins = "*")
public class CarroController {

    private final CarroRepository repository;

    public CarroController(CarroRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<String> criarCarro(@RequestBody Carro carro) {
        try {
            repository.save(carro);
            return ResponseEntity.ok("Salvo com sucesso!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Dados incorretos!");
        }
    }

    // READ (todos)
    @GetMapping
    public List<Carro> mostrar() {
        return repository.findAll();
    }

    // READ (por ID)
    @GetMapping("/{id}")
    public ResponseEntity<Carro> buscarPorId(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<String> atualizar(@PathVariable Integer id, @RequestBody Carro carroAtualizado) {
        return repository.findById(id)
                .map(carro -> {
                    carro.setModelo(carroAtualizado.getModelo());
                    carro.setMarca(carroAtualizado.getMarca());
                    carro.setCor(carroAtualizado.getCor());
                    carro.setVelocidadeMaxima(carroAtualizado.getVelocidadeMaxima());
                    repository.save(carro);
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