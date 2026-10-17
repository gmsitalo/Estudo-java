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

    public int getValorCaixa() {
        return valorCaixa;
    }

    public void setValorCaixa(int valorCaixa) {
        this.valorCaixa = valorCaixa;
    }
}
