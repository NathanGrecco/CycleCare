package br.com.umc.cyclecare.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuaria {

    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String dataNascimento;
    private Ciclo ciclo;

}
