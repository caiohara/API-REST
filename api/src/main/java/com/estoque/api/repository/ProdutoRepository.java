package com.estoque.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.estoque.api.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}

