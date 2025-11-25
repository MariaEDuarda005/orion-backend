package com.poo.orion.Model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "cupom")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Cupom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCupom;

    private String codigo;

    @Column(name = "percentual_desconto")
    private Integer percentualDesconto;

    private boolean ativo;

    @Column(name = "validade_inicio")
    private LocalDate validadeInicio;

    @Column(name = "validade_fim")
    private LocalDate validadeFinal;
}