package com.zerotoone.cadastroProdutos.services;

import com.zerotoone.cadastroProdutos.models.ProdutosModel;
import com.zerotoone.cadastroProdutos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ProdutosModel criarProduto(ProdutosModel produto) {
        return repository.save(produto);
    }

    @Transactional(readOnly = true)
    public List<ProdutosModel> listarTodos() {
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

    @Transactional
    public ProdutosModel atualizarProduto(Integer id, ProdutosModel produto) {

        ProdutosModel produtoEntity = repository.findById(id).orElseThrow(
                () -> new RuntimeException("ID não encontrado!")
        );

        if (produto.getNome() != null) {
            produtoEntity.setNome(produto.getNome());
        }
        if (produto.getDescricao() != null) {
            produtoEntity.setDescricao(produto.getDescricao());
        }
        if (produto.getPreco() != null) {
            produtoEntity.setPreco(produto.getPreco());
        }
        if (produto.getQuantidade() != null) {
            produtoEntity.setQuantidade(produto.getQuantidade());
        }

        return repository.save(produtoEntity);
    }
}
