package com.github.gmsitalo.estudo.dio.abstracao.petshop;

public class Main {
    public static void main(String[] args) {
        Maquina maquina = new Maquina(30, 10);

        Pet dog1 = new Pet("Rex", 12.5, false);
        Pet dog2 = new Pet("Bob", 8.0, false);

        System.out.println("--- CENÁRIO 1: Desistência e máquina suja ---");
        maquina.adicionarPet(dog1);
        maquina.darBanho();
        // Dono desiste no meio do banho
        maquina.retirarPet();

        System.out.println("\nTentando colocar outro pet com a máquina suja:");
        maquina.adicionarPet(dog2); // Deve ser bloqueado!

        System.out.println("\nLimpando a máquina:");
        maquina.limparMaquina(); // Consome 3L água e 1L shampoo

        System.out.println("\n--- CENÁRIO 2: Banho completo com sucesso ---");
        maquina.adicionarPet(dog2);
        maquina.darBanho();
        maquina.finalizarBanho();
        maquina.retirarPet(); // Pet sai limpo!

        System.out.println("\nNíveis restantes:");
        System.out.println("Água: " + maquina.getNivelReservatorioAgua() + "L");
        System.out.println("Shampoo: " + maquina.getNivelReservatorioShampoo() + "L");
    }
}