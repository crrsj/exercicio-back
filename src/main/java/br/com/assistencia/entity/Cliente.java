package br.com.assistencia.entity;

import br.com.assistencia.enums.Veiculo;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String telefone;
    @Enumerated(EnumType.STRING)
    private Veiculo veiculo;
    private int anoModelo;
    private String placa;
    private String descricao;
    private double valor;

}
