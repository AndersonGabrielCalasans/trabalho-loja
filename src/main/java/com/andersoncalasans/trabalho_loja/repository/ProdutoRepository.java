package com.andersoncalasans.trabalho_loja.repository;

import com.andersoncalasans.trabalho_loja.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
