package edu.uea.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.uea.demo.model.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Integer> {

}