package br.com.umc.cyclecare.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ciclo {

    private Long id;
    private String sintoma;
    private Fluxo fluxo;
    private String observacao;
}
