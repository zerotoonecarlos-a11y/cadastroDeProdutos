package com.zerotoone.cadastroProdutos.repository;

import com.zerotoone.cadastroProdutos.models.ProdutosModel;
import org.springframework.data.jpa.repository.JpaContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutosModel, Integer> {

}
