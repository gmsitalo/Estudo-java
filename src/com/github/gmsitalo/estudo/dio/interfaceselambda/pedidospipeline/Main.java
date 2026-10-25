package com.github.gmsitalo.estudo.dio.interfaceselambda.pedidospipeline;

import java.math.BigDecimal;
import java.util.List;

public class Main {
     public static void main(String[] args) {
         List<Pedido> listaPedidos = List.of(
                 new Pedido(1L, "Pedro", BigDecimal.valueOf(750)),
                 new Pedido(2L, "Samara", BigDecimal.valueOf(1250)),
                 new Pedido(3L, "João", BigDecimal.valueOf(300))
         );
         ProcessadorPedidos operacao1 = new ProcessadorPedidos();
         operacao1.processar(listaPedidos);
     }
}
