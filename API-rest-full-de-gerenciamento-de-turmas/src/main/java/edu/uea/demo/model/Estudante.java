package edu.uea.demo.model;

import java.util.List;

import org.hibernate.annotations.ManyToAny;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import lombok.Data;


@Entity
@Data
public class Estudante {
    // id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    


    private String nome;
    private Integer matricula;

    @JsonIgnore
    @ManyToAny
    @JoinTable(
        name = "estudates_turmas",
        joinColumns = @JoinColumn( name = "codigo_estudante"),
        inverseJoinColumns = @JoinColumn(name = "codigo_turmas")
    )
    private List<Turma> turmas;


    public Integer getCodigo() {
        return this.codigo;
    }
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }
    public String getNome() {
        return this.nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Integer getMatricula() {
        return this.matricula;  
    }
    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public List<Turma> getTurmas() {
        return this.turmas;
    }
    public void setTurmas(List<Turma> turmas) {
        this.turmas = turmas;
    }


}
