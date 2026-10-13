package com.github.gmsitalo.estudo.dio.abstracao.banco;

public class Conta {
    private double saldo;
    private double saldoChequeEspecial;
    private final double chequeEspecial;

    public Conta(double depositoInicial) {
        this.saldo = Math.max(depositoInicial, 0);
        this.chequeEspecial = (depositoInicial <= 500) ? depositoInicial * 0.10 : depositoInicial * 0.50;
        this.saldoChequeEspecial = chequeEspecial;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valorDeposito) {
        if (valorDeposito <= 0) {
            System.out.println("O valor de depósito deve ser positivo.");
            return;
        }
        if (this.saldo < 0) {
            double dividaSaldo = Math.abs(this.saldo);
            if (valorDeposito <= dividaSaldo) {
                this.saldo += valorDeposito;
                return;
            }
            else {
                valorDeposito -= dividaSaldo;
                this.saldo = 0;
            }
        }
        if (this.isUsoChequeEspecial()) {
            double dividaCheque = chequeEspecial - saldoChequeEspecial;
            if (valorDeposito <= dividaCheque) {
                this.saldoChequeEspecial += valorDeposito;
            } else {
                this.saldoChequeEspecial = chequeEspecial;
                this.saldo += valorDeposito - dividaCheque;
            }
        } else {
            this.saldo += valorDeposito;
        }
    }

    private void abaterChequeEspecial(double valorAbate) {
        this.saldoChequeEspecial -= valorAbate;
        if (this.saldoChequeEspecial <= 0.0001) {
            this.saldoChequeEspecial = 0;
            this.saldo -= (this.chequeEspecial * 0.2);
        }
    }

    public boolean saque(double valorSaque) {
        if (valorSaque <= this.saldo) {
            this.saldo -= valorSaque;
            return true;
        } else if (valorSaque <= this.saldo + this.saldoChequeEspecial){
            double valorAbatido = valorSaque - this.saldo;
            this.saldo = 0;
            this.abaterChequeEspecial(valorAbatido);
            return true;
        } else {
            System.out.println("Saldo insuficiente");
            return false;
        }
    }

    public void pagarBoleto(double valorBoleto) {
        this.saque(valorBoleto);
    }

    public double getSaldoChequeEspecial() {
        return saldoChequeEspecial;
    }

    public boolean isUsoChequeEspecial() {
        return saldoChequeEspecial < chequeEspecial;
    }
}
