package com.taskapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taskapi.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}