package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.sistema;

public class Vendedor extends Funcionario{
    private int quantidadeVendas;

    public Vendedor(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    @Override
    public boolean isAdministrador() {
        return false;
    }

    public int consultarVendas() throws IllegalAccessException {
        if (!this.isLogged()) {
            throw new IllegalAccessException("Realize o login.");
        }
        return this.quantidadeVendas;
    }

    public void realizarVendas() throws IllegalAccessException {
        if (!this.isLogged()) {
            throw new IllegalAccessException("Realize o login.");
        }
        this.quantidadeVendas++;
    }
}
