package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.sistema;

public class Atendente extends Funcionario{
    private int valorCaixa;

    public Atendente(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    @Override
    public boolean isAdministrador() {
        return false;
    }

    public int fecharCaixa() throws IllegalAccessException {
        if (!this.isLogged()) {
            throw new IllegalAccessException("Realize o login.");
        }
        return valorCaixa;
    }

    public void receberPagamento(int valor) throws IllegalAccessException {
        if (!this.isLogged()) {
            throw new IllegalAccessException("Realize o login.");
        }
        this.valorCaixa += valor;
    }
}
