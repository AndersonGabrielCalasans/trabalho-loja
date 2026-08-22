package com.andersoncalasans.trabalho_loja.repository;

import com.andersoncalasans.trabalho_loja.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
