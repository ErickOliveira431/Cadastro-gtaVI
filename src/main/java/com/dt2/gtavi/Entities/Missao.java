package com.dt2.gtavi.Entities;

import jakarta.persistence.*;

@Entity
public class Missao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titulo;
    private String descricao;
    private Double recompensa;
    private String dificuldade;

    public Missao() {
    }

    public Missao(Integer id, String titulo, String descricao, Double recompensa, String dificuldade) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.recompensa = recompensa;
        this.dificuldade = dificuldade;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getRecompensa() {
        return recompensa;
    }

    public void setRecompensa(Double recompensa) {
        this.recompensa = recompensa;
    }

    public String getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(String dificuldade) {
        this.dificuldade = dificuldade;
    }
}