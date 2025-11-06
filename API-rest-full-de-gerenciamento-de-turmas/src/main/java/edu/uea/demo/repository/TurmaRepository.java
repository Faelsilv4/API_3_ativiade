package edu.uea.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.uea.demo.model.Turma;

public interface TurmaRepository extends JpaRepository<Turma, Integer> {

}