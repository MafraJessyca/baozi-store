package com.baozistore.controller;

import org.springframework.web.bind.annotation.RestController;
import com.baozistore.service.ClienteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.baozistore.model.Cliente;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
public class ClienteController {

    private final ClienteService clienteService;

    // Construtor
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }
    
    // POST
    @PostMapping("/clientes")
    public Cliente cadastrarCliente(@RequestBody Cliente cliente) {
    	return clienteService.cadastrar(cliente);
    }

    // GET: consulta todos 
    @GetMapping("/clientes")
    public List<Cliente> listarClientes() {
    	return clienteService.listarClientes();
    }
    
    // GET: consulta ID
    @GetMapping("/clientes/{id}")
    public Cliente buscarPorId(@PathVariable Long id) {
        return clienteService.buscarPorId(id);
    }
    
    // DELETE: exclui pelo ID
    @DeleteMapping("/clientes/{id}")
    public void excluirCliente(@PathVariable Long id) {
    	clienteService.excluirCliente(id);
    }
}

