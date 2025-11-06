package edu.uea.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.uea.demo.model.Estudante;

public interface EstudanteRepository extends JpaRepository<Estudante, Integer>{

    
} 