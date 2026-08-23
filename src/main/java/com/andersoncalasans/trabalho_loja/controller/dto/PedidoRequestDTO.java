package com.andersoncalasans.trabalho_loja.controller.dto;

import jakarta.validation.constraints.NotNull;

public record PedidoRequestDTO(
        @NotNull(message = "Cliente é obrigatório")
        Long clienteId,

        @NotNull(message = "Produto é obrigatório")
        Long produtoId,

        @NotNull(message = "Quantidade é obrigatória")
        Integer quantidade
) {
}
