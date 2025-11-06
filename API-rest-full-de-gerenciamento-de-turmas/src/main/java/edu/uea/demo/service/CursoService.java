package edu.uea.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.uea.demo.model.Curso;
import edu.uea.demo.repository.CursoRepository;

@Service
public class CursoService {
    @Autowired
    private CursoRepository cursoRepository;


    public List<Curso> listar(){
        return cursoRepository.findAll();


    }

    public Optional <Curso> buscarPorCodigo(Integer codigo){
        return cursoRepository.findById(codigo);


    }

    public Curso salvar(Curso curso){
        return cursoRepository.save(curso);


    }
    public void deletar(Integer codigo){
        cursoRepository.deleteById(codigo);



    }
    public Curso atualizar(Integer codigo, Curso cursoAtualizado){
        Curso cursoEsistete = this.buscarPorCodigo(codigo).orElseThrow(
            ()-> new RuntimeException("Curso não encontrado"));

            
        cursoEsistete.setNome(cursoAtualizado.getNome());
        cursoEsistete.setCodigoCurso(cursoAtualizado.getCodigoCurso());

        return cursoRepository.save(cursoAtualizado);
    }

    

}
