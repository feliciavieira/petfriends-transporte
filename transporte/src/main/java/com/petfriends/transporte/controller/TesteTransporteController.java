package com.petfriends.transporte.controller;

import org.springframework.cloud.stream.binder.test.InputDestination;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class TesteTransporteController {

    private final InputDestination inputDestination;

    public TesteTransporteController(InputDestination inputDestination) {
        this.inputDestination = inputDestination;
    }

    @GetMapping("/teste/pedido-despachado")
    public String simularPedidoDespachado(@RequestParam Long id) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("pedidoId", id);

        inputDestination.send(MessageBuilder.withPayload(payload).build(), "petfriends.pedidos.despachados");

        return "Sucesso! Evento de Pedido Despachado (ID: " + id + ") enviado para o Transporte internamente. Olhe o console!";
    }
}