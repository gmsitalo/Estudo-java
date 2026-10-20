package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.sistema;

public class Vendedor extends Funcionario {
    private int quantidadeVendas;

    public Vendedor(String nome, String email, String senha) {
        super(nome, email, senha);
        this.quantidadeVendas = 0;
    }

    @Override
    public boolean isAdministrador() {
        return false;
    }

    public void realizarVenda() {
        validarAutenticacao();
        this.quantidadeVendas++;
    }

    public int consultarVendas() {
        validarAutenticacao();
        return this.quantidadeVendas;
    }

    public int getQuantidadeVendas() {
        return this.quantidadeVendas;
    }
}