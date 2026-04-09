package com.barella.GerenciamentoDeAutores.Controllers;

import com.barella.GerenciamentoDeAutores.Models.AutorModel;
import com.barella.GerenciamentoDeAutores.Repositories.AutorRepository;
import com.barella.GerenciamentoDeAutores.Services.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {
    @Autowired
    private AutorService autorService;

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deletarAutor(@PathVariable Long id) {
        autorService.deletarAutor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<AutorModel>> listarAutores() {
        List<AutorModel> request = autorService.listarAutores();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping(path ="/{id}")
    public ResponseEntity<AutorModel> buscarAutor(@PathVariable Long id) {
        AutorModel autor = autorService.buscarAutor(id);
        return ResponseEntity.ok().body(autor);
    }

    @PostMapping
    public ResponseEntity<AutorModel> criarAutor(@RequestBody AutorModel autor) {
        AutorModel request = autorService.criarAutor(autor);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(request.getId())
                .toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<AutorModel> atualizar(@RequestBody AutorModel auto, @PathVariable Long id) {
        AutorModel request = autorService.atualizarAutor(auto, id);
        return ResponseEntity.ok().body(request);
    }
}