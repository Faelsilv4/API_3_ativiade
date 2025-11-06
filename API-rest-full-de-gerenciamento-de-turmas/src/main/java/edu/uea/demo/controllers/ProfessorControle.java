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

import edu.uea.demo.model.Professor;
import edu.uea.demo.service.ProfessorService;

@RestController
@RequestMapping("/Professors")
public class ProfessorControle {

    @Autowired
    private ProfessorService professorService;
    

    @GetMapping
    public ResponseEntity<List<Professor>> listarProfessor(){
        return ResponseEntity.ok(professorService.listar());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Professor> buscarProfessorPorCodigo(@PathVariable Integer id){
        return professorService.buscarPorCodigo(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<Professor> salvarProfessor(@RequestBody Professor Professor){
        Professor ProfessorSalvo = professorService.salvar(Professor);
        return ResponseEntity.status(HttpStatus.CREATED).body(ProfessorSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Professor> atualizarProfessor(@PathVariable Integer id, @RequestBody Professor ProfessorAtualizado){
        if(!professorService.buscarPorCodigo(id).isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        ProfessorAtualizado.setCodigo(id);
        Professor ProfessorSalvar = professorService.atualizar(id, ProfessorAtualizado);
        return ResponseEntity.status(HttpStatus.OK).body(ProfessorSalvar);

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProfessor(@PathVariable Integer id){
        if(!professorService.buscarPorCodigo(id).isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        professorService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
