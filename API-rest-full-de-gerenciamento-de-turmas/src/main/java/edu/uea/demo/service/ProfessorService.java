package edu.uea.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.uea.demo.model.Professor;
import edu.uea.demo.repository.ProfessorRepository;

@Service
public class ProfessorService {
    @Autowired
    private ProfessorRepository professorRepository;


    public List<Professor> listar(){
        return professorRepository.findAll();


    }

    public Optional <Professor> buscarPorCodigo(Integer codigo){
        return professorRepository.findById(codigo);


    }

    public Professor salvar(Professor Professor){
        return professorRepository.save(Professor);


    }
    public void deletar(Integer codigo){
        professorRepository.deleteById(codigo);



    }
    public Professor atualizar(Integer codigo, Professor ProfessorAtualizado){
        Professor ProfessorEsistete = this.buscarPorCodigo(codigo).orElseThrow(
            ()-> new RuntimeException("Professor não encontrado"));

            
        ProfessorEsistete.setNome(ProfessorAtualizado.getNome());
        ProfessorEsistete.setEspecialidade(ProfessorAtualizado.getEspecialidade());
        

        return professorRepository.save(ProfessorAtualizado);
    }

    

}
