package com.github.gmsitalo.estudo.dio.estruturascontrole;

import java.util.Scanner;

//Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número;
public class Exercicio1 {
    public static void main(String[] args) {
        Scanner inpuntteclado = new Scanner(System.in);
        int numero;

        System.out.println("Digite um número: ");
        numero = inpuntteclado.nextInt();
        System.out.printf("Tabuada do número %s: \n",numero);
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%s * %s: %s\n",numero, i, numero*i);
        }
    }
}
