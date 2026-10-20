package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.sistema;

public class Atendente extends Funcionario {
    private double valorCaixa;

    public Atendente(String nome, String email, String senha) {
        super(nome, email, senha);
        this.valorCaixa = 0.0;
    }

    @Override
    public boolean isAdministrador() {
        return false;
    }

    public void receberPagamento(double valor) {
        validarAutenticacao();
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor recebido deve ser positivo.");
        }
        this.valorCaixa += valor;
    }

    public double fecharCaixa() {
        validarAutenticacao();
        double total = this.valorCaixa;
        this.valorCaixa = 0.0; // Zera o caixa para o próximo fechamento/turno
        return total;
    }

    public double getValorCaixa() {
        validarAutenticacao();
        return this.valorCaixa;
    }
}