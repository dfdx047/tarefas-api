// SPDX-License-Identifier: MIT
// Copyright (c) 2026 DFD (dfdx047)

package com.example.tarefas.repository;

import com.example.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
