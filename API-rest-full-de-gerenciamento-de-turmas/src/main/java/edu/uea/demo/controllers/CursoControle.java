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


import edu.uea.demo.model.Curso;
import edu.uea.demo.service.CursoService;

@RestController
@RequestMapping("/cursos")
public class CursoControle {

    @Autowired
    private CursoService cursoService;
    

    @GetMapping
    public ResponseEntity<List<Curso>> listarCurso(){
        return ResponseEntity.ok(cursoService.listar());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Curso> buscarCursoPorCodigo(@PathVariable Integer id){
        return cursoService.buscarPorCodigo(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<Curso> salvarCurso(@RequestBody Curso curso){
        Curso cursoSalvo = cursoService.salvar(curso);
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> atualizarCurso(@PathVariable Integer id, @RequestBody Curso cursoAtualizado){
        if(!cursoService.buscarPorCodigo(id).isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        cursoAtualizado.setCodigo(id);
        Curso cursoSalvar = cursoService.atualizar(id, cursoAtualizado);
        return ResponseEntity.status(HttpStatus.OK).body(cursoSalvar);

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCurso(@PathVariable Integer id){
        if(!cursoService.buscarPorCodigo(id).isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        cursoService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }






}
