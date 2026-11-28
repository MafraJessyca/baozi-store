package com.baozistore.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.baozistore.model.Produto;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.baozistore.service.ProdutoService;

@RestController
public class ProdutoController {

	private final ProdutoService produtoService;
    
       // construtor
	public ProdutoController(ProdutoService produtoService) {
	    this.produtoService = produtoService;
	}
    
    	// POST: cadastra no banco de dados
    @PostMapping("/produtos")
    public Produto cadastrarProduto(@RequestBody Produto produto) {
    	return produtoService.cadastrarProduto(produto);
    }
    
    	// GET: listar todos
    @GetMapping("/produtos")
    public List<Produto> listarProdutos() {
        return produtoService.listarProdutos();
    }
    
    	// GET: busca por id
    @GetMapping("/produtos/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id);
    }
    
    	// DELETE: pelo id
    @DeleteMapping("/produtos/{id}")
    public void excluirProduto(@PathVariable Long id) {
    	produtoService.excluirProduto(id);
    }
}