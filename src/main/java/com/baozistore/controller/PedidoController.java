package com.baozistore.controller;

import org.springframework.web.bind.annotation.RestController;
import com.baozistore.service.PedidoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.baozistore.model.Pedido;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;


@RestController
public class PedidoController {

	private final PedidoService pedidoService;

    // Construtor
	public PedidoController(PedidoService pedidoService) {
	    this.pedidoService = pedidoService;
	}
    
    // POST
    @PostMapping("/pedidos")
    public Pedido cadastrarPedido(@RequestBody Pedido pedido) {
    	return pedidoService.cadastrar(pedido);
    }
    
    // GET: consulta todos 
    @GetMapping("/pedidos")
    public List<Pedido> listarPedidos() {
    	return pedidoService.listarPedidos();
    }

    // GET: consulta ID
    @GetMapping("/pedidos/{id}")
    public Pedido buscarPorId(@PathVariable Long id) {
    	return pedidoService.buscarPorId(id);
    }
    
    // DELETE: pelo ID
    @DeleteMapping("/pedidos/{id}")
    public void excluirPedido(@PathVariable Long id) {
    	pedidoService.excluirPedido(id);
    }
}