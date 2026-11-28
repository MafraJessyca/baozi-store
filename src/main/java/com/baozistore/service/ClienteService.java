package com.baozistore.service;

import org.springframework.stereotype.Service;
import com.baozistore.repository.ClienteRepository;
import java.util.List;
import com.baozistore.model.Cliente;

@Service
public class ClienteService {

	private final ClienteRepository clienteRepository;

	// Construtor
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }
    
    // Lista todos
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }
    
    // Cadastra 
    public Cliente cadastrar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }
    
    // Busca ID
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }
    
    // Exclui ID
    public void excluirCliente(Long id) {
        clienteRepository.deleteById(id);
    }
}
