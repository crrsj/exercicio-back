package br.com.assistencia.excessoes;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TratamentoDeExcessoes {

    @ExceptionHandler(ClienteNaoEncontrado.class)
    public ResponseEntity<Mensagem>clienteNaoEncontrado(){
        var mensagem = new Mensagem(HttpStatus.NOT_FOUND,"Cliente não encontrado !");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(mensagem);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?>validandoCampos(MethodArgumentNotValidException ex){
       var erros = ex.getFieldErrors();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros.stream().map(ValidarCampos::new).toList());
    }

}
