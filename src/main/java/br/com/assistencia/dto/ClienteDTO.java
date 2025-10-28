package br.com.assistencia.dto;

import br.com.assistencia.enums.Veiculo;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClienteDTO {
    private Long id;
    @Size(min = 5,max = 100)
    @NotBlank(message = "não pode estar em branco !")
    private String nome;
    @Size(min = 11,max = 11)
    private String telefone;
    private Veiculo veiculo;
    private int anoModelo;
    @Size(min = 8)
    @NotBlank(message = "não pode estar em branco !")
    private String placa;
    private String descricao;
    private double valor;

}
