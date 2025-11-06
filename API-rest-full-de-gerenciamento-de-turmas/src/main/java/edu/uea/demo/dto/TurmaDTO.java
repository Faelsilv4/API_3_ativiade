package edu.uea.demo.dto;

import java.util.List;


import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class TurmaDTO {
    private Integer codigo;

    private Integer codigoTurma;
    private String horario;
    private String professor;

    private List<String> estudates;
    



}
