package com.github.gmsitalo.estudo.dio.classes;

import com.github.gmsitalo.estudo.dio.classes.banco.Conta;

public class Operacao {
    public static void main() {
        Conta conta1 = new Conta( 1000);
        System.out.println("Valor da conta: " + conta1.getSaldo() + ". Valor cheque especial: " + conta1.getSaldoChequeEspecial());

        conta1.pagarBoleto(400);
        System.out.println("Valor da conta: " + conta1.getSaldo() + ". Valor cheque especial: " + conta1.getSaldoChequeEspecial());
        System.out.println("Cheque especial: " + conta1.isUsoChequeEspecial());

        conta1.saque(700);
        System.out.println("Valor da conta: " + conta1.getSaldo() + ". Valor cheque especial: " + conta1.getSaldoChequeEspecial());
        System.out.println("Cheque especial: " + conta1.isUsoChequeEspecial());

        conta1.saque(400);
        System.out.println("Valor da conta: " + conta1.getSaldo() + ". Valor cheque especial: " + conta1.getSaldoChequeEspecial());

        conta1.depositar(200);
        System.out.println("Valor da conta: " + conta1.getSaldo());
    }
}
