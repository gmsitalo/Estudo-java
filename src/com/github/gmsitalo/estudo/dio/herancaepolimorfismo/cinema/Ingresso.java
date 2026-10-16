package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.cinema;

public abstract class Ingresso {
    private double valorBase;
    private String nomeFilme;
    private boolean dublado;

    public Ingresso(double valorBase, String nomeFilme, boolean dublado) {
        if (valorBase <= 0) {
            throw new IllegalArgumentException("O valor base deve ser positivo.");
        }
        this.valorBase = valorBase;
        this.nomeFilme = nomeFilme;
        this.dublado = dublado;
    }

    public abstract double getValorReal();

    public double getValorBase() {
        return valorBase;
    }

    public String getNomeFilme() {
        return nomeFilme;
    }

    public boolean isDublado() {
        return dublado;
    }

    public String getTipoAudio() {
        return dublado ? "Dublado" : "Legendado";
    }
}