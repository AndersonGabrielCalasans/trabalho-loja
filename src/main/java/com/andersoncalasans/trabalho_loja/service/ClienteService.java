package com.andersoncalasans.trabalho_loja.service;

import com.andersoncalasans.trabalho_loja.model.Cliente;
import com.andersoncalasans.trabalho_loja.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente criar(String nome) {
        Cliente novoCliente = new Cliente();
        novoCliente.setNome(nome);
        novoCliente.setClienteDesde(LocalDate.now());

        return repository.save(novoCliente);
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado: " + id));
    }

    public void excluir(Long id) {
        repository.delete(buscarPorId(id));
    }
}
