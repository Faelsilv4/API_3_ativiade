package edu.uea.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.uea.demo.model.Turma;
import edu.uea.demo.repository.TurmaRepository;

@Service
public class TurmaService {
    @Autowired
    private TurmaRepository turmaRepository;


    public List<Turma> listar(){
        return turmaRepository.findAll();


    }

    public Optional <Turma> buscarPorCodigo(Integer codigo){
        return turmaRepository.findById(codigo);


    }

    public Turma salvar(Turma Turma){
        return turmaRepository.save(Turma);


    }
    public void deletar(Integer codigo){
        turmaRepository.deleteById(codigo);



    }
    public Turma atualizar(Integer codigo, Turma TurmaAtualizado){
        Turma TurmaEsistete = this.buscarPorCodigo(codigo).orElseThrow(
            ()-> new RuntimeException("Turma não encontrado"));

            
        TurmaEsistete.setCodigoTurma(TurmaAtualizado.getCodigoTurma());
        TurmaEsistete.setHorario(TurmaAtualizado.getHorario());


        return turmaRepository.save(TurmaAtualizado);
    }

    

}
