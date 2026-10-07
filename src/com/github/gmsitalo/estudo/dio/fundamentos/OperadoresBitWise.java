package com.github.gmsitalo.estudo.dio.fundamentos;

public class OperadoresBitWise {
    public static void main(String[] args) {
        int value1 = -6;
        var binary1 = Integer.toBinaryString(value1);
        System.out.printf("Primeiro número da operação: %s (Representação binária %s)\n", value1,binary1);
        int value2 = 2;
        var binary2 = Integer.toBinaryString(value2);
        System.out.printf("Segundo número da operação: %s (Representação binária %s)\n", value2, binary2);
        var result = value1 >>> value2;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf("%s >>> %s = %s (Representação binária: %s)\n", value1, value2, result, binaryResult);
        /*
        0 = false
        1 = true
        6 = 0000000000000000000000000000110
        2 = 0000000000000000000000000000010
        Operador = | (Retorna verdadeiro se ao menos um dos valores forem verdadeiros)
        6 = 0000000000000000000000000000110

        Operador = & (Retorna verdadeiro se ambos valores forem verdadeiros)
        2 = 0000000000000000000000000000010

        Operador = ^ (Retorna verdadeiro se os valores forem diferentes)
        4 = 0000000000000000000000000000100

        Operador = ~ (Nega os valores)
        6 =  0000000000000000000000000000110
        ~6 = 1111111111111111111111111111001

        Operador = << (Desloca a esquerda a representação binária para o número de casas informado)
        6 = 0000000000000000000000000000110
        6 << 2 = 0000000000000000000000000011000
        6 << 3 = 0000000000000000000000000110000
        6 << 4 = 0000000000000000000000001100000

        Operador = >> (Desloca a direita a representação binária para o número de casas informado)
        6 = 0000000000000000000000000000110
        6 >> 1 = 0000000000000000000000000000011
        6 >> 2 = 0000000000000000000000000000001
        Porém, ele sempre verifica se o número é positivo ou negativo.
        -6 =      11111111111111111111111111111010
        -6 >> 1 = 11111111111111111111111111111101

        Operador = >>> (Desloca a direita a representação binária para o número de casas informado)
        Porém não verifica se o número é positivo ou negativo.
        -6 =       11111111111111111111111111111010
        -6 >>> 1 = 01111111111111111111111111111101
        -6 >>> 2 = 00111111111111111111111111111110

        */
    }
}
