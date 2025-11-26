package com.estoque.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.estoque.api.model.Fornecedor;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {
}
