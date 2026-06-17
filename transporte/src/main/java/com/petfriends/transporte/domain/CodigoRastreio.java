package com.petfriends.transporte.domain;

import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public final class CodigoRastreio {

    private String codigo;

    @Deprecated
    protected CodigoRastreio() {}

    public CodigoRastreio(String codigo) {
        if (codigo == null || !codigo.matches("^[A-Z]{2}[0-9]{9}[A-Z]{2}$")) {
            throw new IllegalArgumentException("Formato do codigo de rastreio invalido.");
        }
        this.codigo = codigo;
    }

    public String getCodigo() { return codigo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CodigoRastreio that = (CodigoRastreio) o;
        return Objects.equals(codigo, that.codigo);
    }

    @Override
    public int hashCode() { return Objects.hash(codigo); }
}