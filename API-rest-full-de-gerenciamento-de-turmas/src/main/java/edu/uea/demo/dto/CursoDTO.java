package edu.uea.demo.dto;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CursoDTO {
    private Integer codigo;
    private String nome;
    private String codigoCurso;
    private List<String> turmas;

}
