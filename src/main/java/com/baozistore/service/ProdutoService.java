package com.baozistore.service;

import org.springframework.stereotype.Service;
import com.baozistore.repository.ProdutoRepository;
import java.util.List;
import com.baozistore.model.Produto;

@Service
public class ProdutoService {

	private final ProdutoRepository produtoRepository;
	
	// Construtor
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
    
    // Busca produtos
    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }
    
    // Cadastra produto
    public Produto cadastrarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }
    
    // Busca ID
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id).orElse(null);
    }
    
    // Exclui ID
    public void excluirProduto(Long id) {
        produtoRepository.deleteById(id);
    }
}