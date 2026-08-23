package com.andersoncalasans.trabalho_loja.controller;

import com.andersoncalasans.trabalho_loja.controller.dto.PedidoRequestDTO;
import com.andersoncalasans.trabalho_loja.model.Pedido;
import com.andersoncalasans.trabalho_loja.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

        private final PedidoService pedidoService;

        public PedidoController(PedidoService pedidoService) {
            this.pedidoService = pedidoService;
        }

        @PostMapping
        public ResponseEntity<Pedido> criar(
                @Valid @RequestBody PedidoRequestDTO request) {

            Pedido response = pedidoService.criar(request);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(response);
        }

        @GetMapping
        public ResponseEntity<List<Pedido>> listar() {

            return ResponseEntity.status(HttpStatus.OK).body(pedidoService.listarTodos());
        }

        @GetMapping("/{id}")
        public ResponseEntity<Pedido> buscarPorId(
                @PathVariable Long id) {

            return ResponseEntity.status(HttpStatus.OK).body(pedidoService.buscarPorId(id));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> excluir(
                @PathVariable Long id) {

            pedidoService.excluir(id);

            return ResponseEntity.noContent().build();
        }
}
