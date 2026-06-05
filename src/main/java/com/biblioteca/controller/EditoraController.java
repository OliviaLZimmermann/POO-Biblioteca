package com.biblioteca.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.biblioteca.model.Editora;
import com.biblioteca.service.EditoraService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

// Controller REST para gerenciamento de Editoras.
// Endpoints disponíveis em: /api/editoras

@RestController
@RequestMapping("/api/editoras")
@Tag(name = "Editoras", description = "Endpoints para gerenciamento de editoras")
public class EditoraController {

    @Autowired
    private EditoraService editoraService;

    @GetMapping
    @Operation(summary = "Listar todas as editoras")
    public ResponseEntity<List<Editora>> listarTodas() {
        return ResponseEntity.ok(editoraService.listarTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar editora por ID")
    public ResponseEntity<Editora> buscarPorId(@PathVariable Long id) {
        return editoraService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Cadastrar nova editora")
    public ResponseEntity<Editora> salvar(@RequestBody Editora editora) {
        return ResponseEntity.status(HttpStatus.CREATED).body(editoraService.salvar(editora));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar editora")
    public ResponseEntity<Editora> atualizar(@PathVariable Long id, @RequestBody Editora editora) {
        try {
            return ResponseEntity.ok(editoraService.atualizar(id, editora));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover editora")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            editoraService.deletar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}