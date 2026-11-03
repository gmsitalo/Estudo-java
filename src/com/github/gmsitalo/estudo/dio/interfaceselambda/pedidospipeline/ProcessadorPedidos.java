package com.github.gmsitalo.estudo.dio.interfaceselambda.pedidospipeline;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.Consumer;

public class ProcessadorPedidos {
    private final Consumer<Pedido> p1 = new Consumer<Pedido>() {
        @Override
        public void accept(Pedido pedido) {
            if(pedido == null) {
                throw new IllegalArgumentException("O pedido não pode ser nulo.");
            }
            System.out.println("Enviando e-mail para " + pedido.cliente() + " no valor de R$ " + pedido.valor());
        }
    };
    private final Consumer<Pedido> p2 = this::registrarLog;
    private final Consumer<Pedido> p3 = this::auditarValor;
    private static final BigDecimal LIMITE_AUDITORIA = BigDecimal.valueOf(1000);

    public void processar(List<Pedido> pedidos) {
        if(pedidos == null) {
            throw new IllegalArgumentException("A lista de pedidos não pode ser nula.");
        }
        pedidos.forEach(p1.andThen(p2).andThen(p3));
    }

    public void registrarLog(Pedido pedido) {
        if(pedido == null) {
            throw new IllegalArgumentException("O pedido não pode ser nulo.");
        }
        System.out.println("Log: Processando pedido #" + pedido.id());
    }

    public void notificarCliente(Pedido pedido) {
        if(pedido == null) {
            throw new IllegalArgumentException("O pedido não pode ser nulo.");
        }
        System.out.println("Enviando e-mail para " + pedido.cliente() + " no valor de R$ " + pedido.valor());
    }

    public void auditarValor(Pedido pedido) {
        if(pedido == null) {
            throw new IllegalArgumentException("O pedido não pode ser nulo.");
        }
        if (pedido.valor().compareTo(LIMITE_AUDITORIA) > 0) {
            System.out.println("Auditoria: Pedido #" + pedido.id() + " retido para análise de antifraude.");
        }
    }
}
