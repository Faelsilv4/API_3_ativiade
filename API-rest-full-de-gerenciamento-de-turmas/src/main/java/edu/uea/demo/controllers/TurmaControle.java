package edu.uea.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.uea.demo.model.Turma;
import edu.uea.demo.service.TurmaService;

@RestController
@RequestMapping("/Turmas")
public class TurmaControle {

    @Autowired
    private TurmaService turmaService;
    

    @GetMapping
    public ResponseEntity<List<Turma>> listarTurma(){
        return ResponseEntity.ok(turmaService.listar());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Turma> buscarTurmaPorCodigo(@PathVariable Integer id){
        return turmaService.buscarPorCodigo(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<Turma> salvarTurma(@RequestBody Turma Turma){
        Turma TurmaSalvo = turmaService.salvar(Turma);
        return ResponseEntity.status(HttpStatus.CREATED).body(TurmaSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Turma> atualizarTurma(@PathVariable Integer id, @RequestBody Turma TurmaAtualizado){
        if(!turmaService.buscarPorCodigo(id).isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        TurmaAtualizado.setCodigo(id);
        Turma TurmaSalvar = turmaService.atualizar(id, TurmaAtualizado);
        return ResponseEntity.status(HttpStatus.OK).body(TurmaSalvar);

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTurma(@PathVariable Integer id){
        if(!turmaService.buscarPorCodigo(id).isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        turmaService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
