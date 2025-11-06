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

import edu.uea.demo.model.Estudante;
import edu.uea.demo.service.EstudanteService;

@RestController
@RequestMapping("/Estudantes")
public class EstudanteControle {

    @Autowired
    private EstudanteService estudanteService;
    

    @GetMapping
    public ResponseEntity<List<Estudante>> listarEstudante(){
        return ResponseEntity.ok(estudanteService.listar());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Estudante> buscarEstudantePorCodigo(@PathVariable Integer id){
        return estudanteService.buscarPorCodigo(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<Estudante> salvarEstudante(@RequestBody Estudante Estudante){
        Estudante EstudanteSalvo = estudanteService.salvar(Estudante);
        return ResponseEntity.status(HttpStatus.CREATED).body(EstudanteSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudante> atualizarEstudante(@PathVariable Integer id, @RequestBody Estudante EstudanteAtualizado){
        if(!estudanteService.buscarPorCodigo(id).isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        EstudanteAtualizado.setCodigo(id);
        Estudante EstudanteSalvar = estudanteService.atualizar(id, EstudanteAtualizado);
        return ResponseEntity.status(HttpStatus.OK).body(EstudanteSalvar);

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarEstudante(@PathVariable Integer id){
        if(!estudanteService.buscarPorCodigo(id).isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        estudanteService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
