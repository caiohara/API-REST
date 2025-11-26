package com.estoque.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.estoque.api.model.Produto;
import com.estoque.api.model.Categoria;
import com.estoque.api.model.Fornecedor;
import com.estoque.api.repository.ProdutoRepository;
import com.estoque.api.repository.CategoriaRepository;
import com.estoque.api.repository.FornecedorRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    // Criar Produto
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Produto produto) {

        if (!categoriaRepository.existsById(produto.getCategoria().getId())) {
            return ResponseEntity.badRequest().body("Categoria inválida!");
        }

        if (!fornecedorRepository.existsById(produto.getFornecedor().getId())) {
            return ResponseEntity.badRequest().body("Fornecedor inválido!");
        }

        Produto novoProduto = produtoRepository.save(produto);
        return ResponseEntity.status(201).body(novoProduto);
    }

    // Listar todos
    @GetMapping
    public List<Produto> getAll() {
        return produtoRepository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Produto> getById(@PathVariable Long id) {
        return produtoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Produto produtoAtualizado) {

        return produtoRepository.findById(id).map(produto -> {

            if (!categoriaRepository.existsById(produtoAtualizado.getCategoria().getId())) {
                return ResponseEntity.badRequest().body("Categoria inválida!");
            }

            if (!fornecedorRepository.existsById(produtoAtualizado.getFornecedor().getId())) {
                return ResponseEntity.badRequest().body("Fornecedor inválido!");
            }

            produto.setNome(produtoAtualizado.getNome());
            produto.setPreco(produtoAtualizado.getPreco());
            produto.setQuantidade(produtoAtualizado.getQuantidade());
            produto.setCategoria(produtoAtualizado.getCategoria());
            produto.setFornecedor(produtoAtualizado.getFornecedor());

            Produto atualizado = produtoRepository.save(produto);
            return ResponseEntity.ok(atualizado);

        }).orElse(ResponseEntity.notFound().build());
    }

    // Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!produtoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        produtoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
