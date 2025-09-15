package com.seuprojeto.esteira_backend.service;

import com.seuprojeto.esteira_backend.model.Produto;
import com.seuprojeto.esteira_backend.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto salvarProduto(Produto produto) {
        // Exemplo: profundidade fixa de 0.2m
        double profundidade = 0.2;
        double volume = produto.getAltura() * produto.getLargura() * profundidade;
        produto.setVolume(volume);

        if (volume > 0) {
            produto.setDensidade(produto.getPeso() / volume);
        } else {
            produto.setDensidade(0.0);
        }

        return repository.save(produto);
    }

    // Método para listar todos os produtos
    public List<Produto> listarProdutos() {
        return repository.findAll();
    }
}
