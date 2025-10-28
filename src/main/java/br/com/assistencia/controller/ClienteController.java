package br.com.assistencia.controller;

import br.com.assistencia.dto.ClienteDTO;
import br.com.assistencia.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ClienteDTO>salvarCliente(@RequestBody @Valid  ClienteDTO clienteDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.salvarCliente(clienteDTO));
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>>listarClientes(){
        return ResponseEntity.status(HttpStatus.OK).body(clienteService.listarClientes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO>buscarPorId(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(clienteService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO>atualizarClientes(@PathVariable Long id,@RequestBody ClienteDTO clienteDTO){
        return ResponseEntity.status(HttpStatus.OK).body(clienteService.atualizarClientes(id,clienteDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>excluirClientes(@PathVariable Long id){
        clienteService.excluirCliente(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
