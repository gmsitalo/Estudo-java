package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.cinema;

public class IngressoFamilia extends Ingresso {
    private int numeroPessoas;

    public IngressoFamilia(double valorBase, String nomeFilme, boolean dublado, int numeroPessoas) {
        super(valorBase, nomeFilme, dublado);
        if (numeroPessoas <= 0) {
            throw new IllegalArgumentException("O número de pessoas deve ser maior que zero.");
        }
        this.numeroPessoas = numeroPessoas;
    }

    @Override
    public double getValorReal() {
        double total = getValorBase() * this.numeroPessoas;

        if (this.numeroPessoas > 3) {
            total *= 0.95;
        }

        return total;
    }

    public int getNumeroPessoas() {
        return numeroPessoas;
    }
}
