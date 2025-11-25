package com.poo.orion.Model;

import com.poo.orion.Enum.Categoria;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "produto")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProduto;

    private String imagem;
    private String descricao;
    private String nome;
    private int estoque;
    private BigDecimal preco;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;
}
