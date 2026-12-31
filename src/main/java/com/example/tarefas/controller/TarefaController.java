// SPDX-License-Identifier: MIT
// Copyright (c) 2026 DFD (dfdx047)

package com.example.tarefas.controller;

import com.example.tarefas.exception.RecursoNaoEncontradoException;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.repository.TarefaRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa tarefa) {
        Tarefa salva = repository.save(tarefa);
        return ResponseEntity.created(URI.create("/api/tarefas/" + salva.getId())).body(salva);
    }

    @GetMapping
    public List<Tarefa> listarTodas() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Tarefa buscarPorId(@PathVariable("id") Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa id=" + id + " não encontrada"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setNome(tarefa.getNome());
                    existente.setDataEntrega(tarefa.getDataEntrega());
                    existente.setResponsavel(tarefa.getResponsavel());
                    repository.save(existente);
                    return ResponseEntity.ok(existente);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable("id") Long id) {
        Tarefa existente = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa id=" + id + " não encontrada"));
        repository.delete(existente);
        return ResponseEntity.noContent().build();
    }
}