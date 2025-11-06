package edu.uea.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.uea.demo.model.Estudante;
import edu.uea.demo.repository.EstudanteRepository;

@Service
public class EstudanteService {
    @Autowired
    private EstudanteRepository estudanteRepository;


    public List<Estudante> listar(){
        return estudanteRepository.findAll();


    }

    public Optional <Estudante> buscarPorCodigo(Integer codigo){
        return estudanteRepository.findById(codigo);


    }

    public Estudante salvar(Estudante Estudante){
        return estudanteRepository.save(Estudante);


    }
    public void deletar(Integer codigo){
        estudanteRepository.deleteById(codigo);



    }
    public Estudante atualizar(Integer codigo, Estudante EstudanteAtualizado){
        Estudante EstudanteEsistete = this.buscarPorCodigo(codigo).orElseThrow(
            ()-> new RuntimeException("Estudante não encontrado"));

            
        EstudanteEsistete.setNome(EstudanteAtualizado.getNome());
        EstudanteEsistete.setMatricula(EstudanteAtualizado.getMatricula());


        return estudanteRepository.save(EstudanteAtualizado);
    }

    

}
