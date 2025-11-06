package edu.uea.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.uea.demo.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Integer>{

    
} 