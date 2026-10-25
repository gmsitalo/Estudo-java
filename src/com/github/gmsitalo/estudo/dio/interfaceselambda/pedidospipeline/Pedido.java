package com.github.gmsitalo.estudo.dio.interfaceselambda.pedidospipeline;

import java.math.BigDecimal;

public record Pedido(Long id, String cliente, BigDecimal valor) {
}
