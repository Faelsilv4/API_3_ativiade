package edu.uea.demo.model;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Data;


@Entity
@Data
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;

    private Integer codigoTurma;
    private String horario;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "curso_da_turma")
    private Curso curso;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "profesor_da_turma")
    private Professor professor;


    @JsonIgnore
    @ManyToMany(mappedBy = "turmas") 
    private List<Estudante> estudates;


    public Integer getCodigo() {
        return this.codigo;
    }
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }
    public Integer getCodigoTurma() {
        return this.codigoTurma;
    }
    public void setCodigoTurma(Integer codigoTurma) {
        this.codigoTurma = codigoTurma;
    }
    public String getHorario() {
        return this.horario;
    }
    public void setHorario(String horario) {
        this.horario = horario;
    }
    public Curso getCurso() {
        return this.curso;
    }
    public void setCurso(Curso curso) {
        this.curso = curso;
    }
    public Professor getProfessor() {
        return this.professor;
    }
    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
    public List<Estudante> getEstudates() {
        return this.estudates;
    }
    public void setEstudates(List<Estudante> estudates) {
        this.estudates = estudates;
    }
    
}
