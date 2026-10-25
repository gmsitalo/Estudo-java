package com.github.gmsitalo.estudo.dio.interfaceselambda.folhadepagamento;

import java.math.BigDecimal;

public class RegrasFolha {

    private final BigDecimal BONUS = new BigDecimal("0.15");


    public boolean filtroElegibilidade(Colaborador colaborador) {
        if(colaborador == null) {
            throw new IllegalArgumentException("O colaborador não pode ser nulo.");
        }
        return !colaborador.cargo().equalsIgnoreCase("Estagiário");
    }
    public BigDecimal calcularBonus(Colaborador colaborador) {
        if(colaborador == null) {
            throw new IllegalArgumentException("O colaborador não pode ser nulo.");
        }
        return colaborador.salario().multiply(BONUS);
    }
    public void enviarComprovante(String recibo) {
        if(recibo == null || recibo.isEmpty()) {
            throw new IllegalArgumentException("String não pode ser nula.");
        }
        System.out.println("Comprovante enviado -> " + recibo);
    }
}
