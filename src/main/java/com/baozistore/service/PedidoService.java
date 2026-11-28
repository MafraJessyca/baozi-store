package com.baozistore.service;

import org.springframework.stereotype.Service;
import com.baozistore.repository.PedidoRepository;
import java.util.List;
import com.baozistore.model.Pedido;

@Service
public class PedidoService {
	
	private final PedidoRepository pedidoRepository;

	// Construtor
	public PedidoService(PedidoRepository pedidoRepository) {
	    this.pedidoRepository = pedidoRepository;
	}
	
	// Lista todos 
	public List<Pedido> listarPedidos() {
	    return pedidoRepository.findAll();
	}
	
	// Cadastra
	public Pedido cadastrar(Pedido pedido) {
	    return pedidoRepository.save(pedido);
	}
	
	// Busca ID
	public Pedido buscarPorId(Long id) {
	    return pedidoRepository.findById(id).orElse(null);
	}

	// Exclui ID
	public void excluirPedido(Long id) {
	    pedidoRepository.deleteById(id);
	}
}