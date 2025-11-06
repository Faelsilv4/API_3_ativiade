package edu.uea.demo.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProfessoresDTO {

    private Integer codigo;
    private String nome;
    private String especialidade;

}
