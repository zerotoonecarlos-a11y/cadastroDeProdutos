package com.zerotoone.cadastroProdutos.controllers;

import com.zerotoone.cadastroProdutos.models.ProdutosModel;
import com.zerotoone.cadastroProdutos.services.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> salvarProduto(@RequestBody ProdutosModel produto){
        service.criarProduto(produto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutosModel> buscarProduto(@PathVariable Integer id){
        return ResponseEntity.ok(service.encontrarProduto(id));
    }

    @GetMapping
    public ResponseEntity<List<ProdutosModel>> listarTodosProdutos(){
        return  ResponseEntity.ok(service.listarTodos());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Integer id){
        service.deletarProduto(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutosModel> atualizarProduto(
            @PathVariable Integer id,
            @RequestBody ProdutosModel produto) {

        ProdutosModel atualizado = service.atualizarProduto(id, produto);
        return ResponseEntity.ok(atualizado);
    }
}
