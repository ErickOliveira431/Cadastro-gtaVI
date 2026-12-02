package com.dt2.gtavi.Entities;

import jakarta.persistence.*;

@Entity
public class Arma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;
    private String tipo;
    private Integer dano;

    public Arma() {
    }

    public Arma(Integer id, String nome, String tipo, Integer dano) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.dano = dano;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getDano() {
        return dano;
    }

    public void setDano(Integer dano) {
        this.dano = dano;
    }
}