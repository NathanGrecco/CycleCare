package br.com.umc.cyclecare.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CalendarioCiclo {

    private Long id;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private List<Ciclo> diasDoCiclo;
}
