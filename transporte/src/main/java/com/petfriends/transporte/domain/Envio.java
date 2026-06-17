package com.petfriends.transporte.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "envios")
public class Envio implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long pedidoId;

    @Column(nullable = false)
    private String statusEnvio;

    @Embedded
    private CodigoRastreio codigoRastreio;

    public Envio() {}

    public Envio(Long pedidoId, String statusEnvio, CodigoRastreio codigoRastreio) {
        this.pedidoId = pedidoId;
        this.statusEnvio = statusEnvio;
        this.codigoRastreio = codigoRastreio;
    }

    public Long getId() { return id; }
    public Long getPedidoId() { return pedidoId; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }
    public String getStatusEnvio() { return statusEnvio; }
    public void setStatusEnvio(String statusEnvio) { this.statusEnvio = statusEnvio; }
    public CodigoRastreio getCodigoRastreio() { return codigoRastreio; }
    public void setCodigoRastreio(CodigoRastreio codigoRastreio) { this.codigoRastreio = codigoRastreio; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Envio envio = (Envio) o;
        return Objects.equals(id, envio.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}