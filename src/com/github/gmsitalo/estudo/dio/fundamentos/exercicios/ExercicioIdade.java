package com.github.gmsitalo.estudo.dio.fundamentos.exercicios;

import java.time.Year;
import java.util.Scanner;

//Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"
//Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas
public class ExercicioIdade {
    public static void main(String[] args) {
        Scanner scannerReader = new Scanner(System.in);
        String nome, nome2;
        int anonascimento, anonascimento2;
        int anoAtual = Year.now().getValue();
        int idade, idade2, diferenca;

        System.out.println("Digite o seu nome:");
        nome = scannerReader.nextLine();
        System.out.println("Digite sua data de nascimento:");
        anonascimento = scannerReader.nextInt();
        scannerReader.nextLine();

        idade = anoAtual - anonascimento;

        System.out.printf("Olá %s você tem %s anos \n", nome, idade);

        System.out.println("Digite o seu nome:");
        nome2 = scannerReader.nextLine();

        System.out.println("Digite sua data de nascimento:");
        anonascimento2 = scannerReader.nextInt();
        idade2 = anoAtual - anonascimento2;

        System.out.printf("Olá %s você tem %s anos \n", nome2, idade2);
        diferenca = idade - idade2;
        if (diferenca<0) {
            diferenca = diferenca * -1;
        }

        System.out.printf("A diferença de idade entre %s e %s é de %s anos", nome, nome2, diferenca);

        scannerReader.close();
    }
}