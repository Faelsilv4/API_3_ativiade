package edu.uea.demo.dto;

import java.util.List;

import edu.uea.demo.model.Turma;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class EstudntesDTO {

    private Integer codigo;
    private String nome;
    private Integer matricula;
    private List<Turma> turmas;
}
