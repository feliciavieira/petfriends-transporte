package com.petfriends.transporte.service;

import com.petfriends.transporte.domain.Envio;
import com.petfriends.transporte.domain.CodigoRastreio;
import com.petfriends.transporte.repository.EnvioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.Map;
import java.util.function.Consumer;

@Configuration
public class TransporteEventConsumerService {

    private final EnvioRepository repository;

    public TransporteEventConsumerService(EnvioRepository repository) {
        this.repository = repository;
    }

    @Bean
    public Consumer<Map<String, Object>> receberPedidoDespachado() {
        return payload -> {
            System.out.println("TRANSPORTE - Evento recebido: " + payload);
            Long pedidoId = Long.valueOf(payload.get("pedidoId").toString());

            CodigoRastreio codigoValido = new CodigoRastreio("BR123456789BR");
            Envio novoEnvio = new Envio(pedidoId, "EM_TRANSITO", codigoValido);

            repository.save(novoEnvio);
            System.out.println("TRANSPORTE - Registro de envio gerado para o pedido: " + pedidoId);
        };
    }
}