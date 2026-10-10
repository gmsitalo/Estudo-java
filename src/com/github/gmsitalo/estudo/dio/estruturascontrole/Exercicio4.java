package com.github.gmsitalo.estudo.dio.estruturascontrole;

import java.util.Locale;
import java.util.Scanner;

//Escreva um código onde o usuário informa um número inicial, posteriormente irá informar outros N números, a execução do código irá continuar até que o número informado dividido pelo primeiro número tenha resto diferente de 0 na divisão, números menores que o primeiro número devem ser ignorados
public class Exercicio4 {
    public static void main(String[] args) {
        Scanner inpuntteclado = new Scanner(System.in).useLocale(Locale.US);
        int numero1, numero2;

        System.out.println("Digite um numero: ");
        numero1 = inpuntteclado.nextInt();
        do {
            System.out.println("Digite outro numero:");
            numero2 = inpuntteclado.nextInt();
        } while ((numero2 < numero1) || ((numero2 % numero1) == 0));
    }
}
