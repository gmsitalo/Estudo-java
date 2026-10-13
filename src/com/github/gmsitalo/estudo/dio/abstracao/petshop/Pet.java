package com.github.gmsitalo.estudo.dio.abstracao.petshop;

public class Pet {
    private String nome;
    private double peso;
    private boolean limpo;

    public Pet(String nome, double peso, boolean islimpo) {
        this.nome = nome;
        this.peso = peso;
        this.limpo = islimpo;
    }

    public String getNome() {
        return this.nome;
    }

    public double getPeso() {
        return peso;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public boolean isLimpo() {
        return limpo;
    }

    public void setLimpo(boolean limpo) {
        this.limpo = limpo;
    }
}
