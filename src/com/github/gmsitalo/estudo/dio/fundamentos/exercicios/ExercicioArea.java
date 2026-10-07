package com.github.gmsitalo.estudo.dio.fundamentos.exercicios;

import java.util.Scanner;

//Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela
//fórmula: área=lado X lado
//Escreva um código que receba a base e a alturade um retângulo, calcule sua área e exiba na tela
//fórmula: área=base X altura
public class ExercicioArea {
    public static void main(String[] args) {
        Scanner scannerReader = new Scanner(System.in);
        int lado;

        System.out.println("Digite o tamanho do lado do quadrado: ");
        lado = scannerReader.nextInt();
        System.out.printf("A área do quadrado é %s \n", calculoAreaQuadrado(lado));

        System.out.println("Digite a base do triângulo: ");
        int base = scannerReader.nextInt();
        System.out.println("Digite a altura do triângulo: ");
        int altura = scannerReader.nextInt();
        System.out.printf("A área do triangulo é %s \n", calculoAreaTriangulo(base, altura));

        scannerReader.close();
    }
    static int calculoAreaQuadrado(int lado) {
        int area = lado * lado;
        return area;
    }
    static int calculoAreaTriangulo(int base, int altura) {
        int area = base * altura;
        return area;
    }
}
