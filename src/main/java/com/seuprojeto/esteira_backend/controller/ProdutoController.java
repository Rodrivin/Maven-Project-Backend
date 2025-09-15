package com.seuprojeto.esteira_backend.controller;

import com.seuprojeto.esteira_backend.model.Produto;
import com.seuprojeto.esteira_backend.service.ProdutoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "*") // libera para o frontend React Native
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    public Produto adicionar(@RequestBody Produto produto) {
        return service.salvarProduto(produto);
    }

    @GetMapping
    public List<Produto> listar() {
        return service.listarProdutos(); // ✅ Agora funciona certinho
    }
}
