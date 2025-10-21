package com.example.api_tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.api_tarefas.entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}
