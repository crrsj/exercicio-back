package br.com.assistencia.service;

import br.com.assistencia.dto.ClienteDTO;
import br.com.assistencia.entity.Cliente;
import br.com.assistencia.excessoes.ClienteNaoEncontrado;
import br.com.assistencia.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ModelMapper modelMapper;

    public ClienteDTO salvarCliente(ClienteDTO clienteDTO){
        var salvar = modelMapper.map(clienteDTO, Cliente.class);
        var clienteSalvo = clienteRepository.save(salvar);
        return modelMapper.map(clienteSalvo, ClienteDTO.class);
    }

    public List<ClienteDTO>listarClientes(){
        return clienteRepository.findAll().stream().map(listar->modelMapper.map(listar, ClienteDTO.class)).toList();
    }
    public ClienteDTO buscarPorId(Long id){
        var buscar = clienteRepository.findById(id).orElseThrow(ClienteNaoEncontrado::new);
        return modelMapper.map(buscar, ClienteDTO.class);
    }

    public ClienteDTO atualizarClientes(Long id, ClienteDTO clienteDTO){
        var atualizar = clienteRepository.findById(id).orElseThrow(ClienteNaoEncontrado::new);
        modelMapper.map(clienteDTO,atualizar);
        var clienteAtualizado = clienteRepository.save(atualizar);
        return modelMapper.map(clienteAtualizado, ClienteDTO.class);
    }

    public void excluirCliente(Long id){
        if (clienteRepository.existsById(id)){
            clienteRepository.deleteById(id);
        }else {
            throw new ClienteNaoEncontrado();
        }

    }
}
