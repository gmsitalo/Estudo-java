package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.cinema;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        double valorBase = 40.0;
        String filme = "Interestelar";


        List<Ingresso> ingressos = List.of(
                new IngressoInteira(valorBase, filme, false),
                new MeiaEntrada(valorBase, filme, false),
                new IngressoFamilia(valorBase, filme, true, 3),
                new IngressoFamilia(valorBase, filme, true, 4)
        );

        for (Ingresso ingresso : ingressos) {
            imprimirRecibo(ingresso);
        }
    }

    public static void imprimirRecibo(Ingresso ingresso) {
        System.out.printf("Tipo: %-16s | Filme: %s (%s) | Valor: R$ %.2f%n",
                ingresso.getClass().getSimpleName(),
                ingresso.getNomeFilme(),
                ingresso.getTipoAudio(),
                ingresso.getValorReal());
    }
}
