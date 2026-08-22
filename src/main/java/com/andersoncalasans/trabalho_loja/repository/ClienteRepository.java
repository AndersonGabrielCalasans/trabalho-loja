package com.andersoncalasans.trabalho_loja.repository;

import com.andersoncalasans.trabalho_loja.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
