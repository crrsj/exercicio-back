package br.com.assistencia.excessoes;

import org.springframework.http.HttpStatus;

public record Mensagem(HttpStatus status,String mensagem) {
}
