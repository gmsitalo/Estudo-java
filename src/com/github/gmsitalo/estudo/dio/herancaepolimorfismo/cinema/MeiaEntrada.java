package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.cinema;

public class MeiaEntrada extends Ingresso {

    public MeiaEntrada(double valorBase, String nomeFilme, boolean dublado) {
        super(valorBase, nomeFilme, dublado);
    }

    @Override
    public double getValorReal() {
        return getValorBase() / 2.0;
    }
}