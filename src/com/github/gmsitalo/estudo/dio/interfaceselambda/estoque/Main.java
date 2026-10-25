package com.github.gmsitalo.estudo.dio.interfaceselambda.estoque;

import java.util.List;
import java.util.function.Consumer;

public class Main {
    private final static List<ItemEstoque> todosOsItens = List.of(
            new ItemEstoque("Mouse",6),
            new ItemEstoque("Teclado", 3),
            new ItemEstoque("Fone sem fio", 2)
    );
    public static void main(String[] args) {

        executarAuditoria(todosOsItens, System.out::println);
        executarAuditoria(todosOsItens, item -> {
            if (item.quantidade() < 5) {
                System.out.println("ALERTA DE REPOSIÇÃO: " + item.nome());
            }
        });

    }
    public static void executarAuditoria(List<ItemEstoque> itens, Consumer<ItemEstoque> regraDeAuditoria) {
        itens.forEach(regraDeAuditoria);
    }
}
