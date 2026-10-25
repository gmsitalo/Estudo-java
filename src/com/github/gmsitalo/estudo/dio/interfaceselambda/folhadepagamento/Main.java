package com.github.gmsitalo.estudo.dio.interfaceselambda.folhadepagamento;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Colaborador> colaboradors = List.of(
                new Colaborador("Pedro","Analista Senior", BigDecimal.valueOf(8000)),
                new Colaborador("Luis","Analista Junior", BigDecimal.valueOf(3500)),
                new Colaborador("Paula","Estagiário", BigDecimal.valueOf(1200)),
                new Colaborador("Maria","Analista Pleno", BigDecimal.valueOf(5000))
        );
        RegrasFolha regras = new RegrasFolha();

        processarFolha(
                colaboradors,
                c -> regras.filtroElegibilidade(c),
                c -> regras.calcularBonus(c),
                texto -> regras.enviarComprovante(texto)
        );

    }
    public static void processarFolha(
        List<Colaborador> equipe,
        Predicate<Colaborador> filtroElegibilidade,
        Function<Colaborador, BigDecimal> regraCalculoBonus,
        Consumer<String> enviadorComprovante
    ) {
        equipe.forEach(colaborador -> {
            if (filtroElegibilidade.test(colaborador)) {
                BigDecimal bonus = regraCalculoBonus.apply(colaborador);
                String recibo = "Pix de bônus R$ " + bonus + " enviado para " + colaborador.nome();
                enviadorComprovante.accept(recibo);
            }
        });
    }
}
