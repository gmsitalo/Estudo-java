package com.github.gmsitalo.estudo.dio.estruturascontrole;

import java.util.Locale;
import java.util.Scanner;

//Escreva um código que o usuário entre com um primeiro número, um segundo número maior que o primeiro e escolhe entre a opção par e impar, com isso o código deve informar todos os números pares ou ímpares (de acordo com a seleção inicial) no intervalo de números informados, incluindo os números informados e em ordem decrescente;
public class Exercicio3 {
    public static void main(String[] args) {
        Scanner inpuntteclado = new Scanner(System.in).useLocale(Locale.US);
        int numero1, numero2;

        System.out.println("Digite um numero: ");
        numero1 = inpuntteclado.nextInt();
        System.out.println("Digite outro numero maior que o anterior: ");
        numero2 = inpuntteclado.nextInt();
        while (numero2 < numero1) {
            System.out.println("O numero não é maior que o anterior digite outro número:");
            numero2 = inpuntteclado.nextInt();
        }
        inpuntteclado.nextLine();
        System.out.println("Digite P para par ou I impar:");
        String parImpar = inpuntteclado.nextLine();
        if (parImpar.equalsIgnoreCase("p")) {
            System.out.println("Os números pares do intervalo entre os números são: ");
            for (int i = numero2; i >= numero1; i--) {
                if (i % 2 == 0) {
                    System.out.printf("%s \n", i);
                }
            }
        } else if (parImpar.equalsIgnoreCase("i")){
                System.out.println("Os números impares do intervalo entre os números é: ");
                for (int i = numero2; i >= numero1; i--) {
                    if (i % 2 != 0) {
                        System.out.printf("%s \n", i);
                    }
                }
        } else {
            System.out.println("Resposta invalida.");
        }
    }
}
