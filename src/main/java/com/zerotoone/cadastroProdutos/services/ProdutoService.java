package com.zerotoone.cadastroProdutos.services;


import com.zerotoone.cadastroProdutos.models.ProdutosModel;
import com.zerotoone.cadastroProdutos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.beans.Transient;
import java.util.List;

@Service
public class ProdutoService {

    private ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repositorie) {
        this.repository = repositorie;
    }

    public ProdutosModel criarProduto(ProdutosModel produto) {
        return repository.save(produto);
    }

    @Transactional(readOnly = true)
    public List<ProdutosModel> ListarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public ProdutosModel encontrarProduto(Integer id) {
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Produto não encontrado! :( ")
        );
    }

    @Transactional
    public void deletarProduto(Integer id) {
        ProdutosModel produto = repository.findById(id).orElseThrow(
                () -> new RuntimeException("ID não encontrado!")
        );
        repository.delete(produto);
    }

    public ProdutosModel atualizarProduto(Integer id, ProdutosModel produto) {

        ProdutosModel produtoEntity = repository.findById(id).orElseThrow(
                () -> new RuntimeException("ID não encontrado!")
        );

        ProdutosModel produtoAtualizado = ProdutosModel.builder()

                .nome(produto.getNome() != null ?
                        produto.getNome() : produtoEntity.getNome())
                .descricao(produto.getDescricao() != null ?
                        produto.getDescricao() : produtoEntity.getDescricao())
                .preco(produto.getPreco() != null ?
                        produto.getPreco() : produtoEntity.getPreco())
                .quantidade(produto.getQuantidade() != null ?
                        produto.getQuantidade() : produtoEntity.getQuantidade() )
                .build();

        return repository.save(produtoAtualizado);
    }


}

