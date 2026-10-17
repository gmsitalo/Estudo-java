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

    public int getQuantidadeVendas() {
        if (!this.isLogged()) {
            throw new IllegalAccessException("Realize o login.")
        }
        return quantidadeVendas;
    }

    public void setQuantidadeVendas(int quantidadeVendas) {
        if (!this.isLogged()) {
            throw new IllegalAccessException("Realize o login.")
        }
        this.quantidadeVendas = quantidadeVendas;
    }
}
