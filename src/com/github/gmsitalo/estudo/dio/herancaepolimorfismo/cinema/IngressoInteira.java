package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.cinema;

public class IngressoInteira extends Ingresso {

    public IngressoInteira(double valorBase, String nomeFilme, boolean dublado) {
        super(valorBase, nomeFilme, dublado);
    }

    @Override
    public double getValorReal() {
        return getValorBase();
    }
}
