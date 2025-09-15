package com.seuprojeto.esteira_backend.repository;

import com.seuprojeto.esteira_backend.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
