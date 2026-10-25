package com.github.gmsitalo.estudo.dio.interfaceselambda.estoque;
public record ItemEstoque(String nome, int quantidade) {
    public ItemEstoque {
        if (nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome não pode ser null ou vázio.");
        }
        if (quantidade < 0){
            throw new IllegalArgumentException("Quantidade não pode ser negativa.");
        }
    }
}
