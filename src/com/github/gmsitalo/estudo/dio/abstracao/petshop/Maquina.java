package com.github.gmsitalo.estudo.dio.abstracao.petshop;

public class Maquina {
    private static final int capacidadeReservatorioAgua = 30;
    private static final int capacidadeReservatorioShampoo = 10;
    private static final int capacidadeMaximaAbastecimento = 2;
    private int nivelReservatorioAgua, nivelReservatorioShampoo;
    private boolean limpa, ligada;
    private Pet pet;

    public boolean temPet() {
        return Pet != null;
    }
    private boolean taLimpa() {
        return limpa;
    }
    public boolean darBanho() {

        if (!this.temPet()) {
            System.out.println("Não há um pet ná máquina.");
            return false;
        }
        if (!limpa) {
            System.out.println("Limpe a máquina");
            return false;
        }
        if (this.nivelReservatorioAgua < 10 || this.nivelReservatorioShampoo < 2) {
            System.out.println("Cheque os reservatórios, quantidade insuficiente.");
            return false;
        }
        this.ligada = true;
        System.out.println("Banho iniciado.");
    }

    public boolean retirarPet() {
        if (!this.temPet()) {
            System.out.println("Não há pet na maquina");
            return false;
        }
        if (!this.pet.isLimpo()) {
            this.limpa = false;
            this.pet = null;
            return true;
        }
        this.pet = null;
        return true;
    }

    public boolean finalizarBanho () {
        if(!this.temPet()) {
            System.out.println("Não há pets no banho. Inicie o banho.");
            return false;
        }
        this.pet.setLimpo(true);
        this.retirarPet();
        this.nivelReservatorioAgua -= 10;
        this.nivelReservatorioShampoo -= 2;
        this.ligada = false;
        return true;
    }

    public void adicionarPet(Pet novoPet) {
        if(this.temPet()) {
            System.out.println("Já há um pet ná máquina.");
        }
        this.pet = novoPet;
    }

    public boolean abastecerComAgua(int quantidade) {
        if (nivelReservatorioAgua > (capacidadeReservatorioAgua - capacidadeMaximaAbastecimento)) {
            System.out.println("Não há capacidade para mais água.");
            return false;
        }
        if (quantidade > capacidadeMaximaAbastecimento) {
            System.out.println("Diminua a quantidade adicionada.");
            return false;
        }
        System.out.println("Quantidade adicionada.");
        this.nivelReservatorioAgua += quantidade;
        return true;
    }

    public boolean abastecerComShampoo(int quantidade) {
        if (nivelReservatorioAgua > (capacidadeReservatorioShampoo - capacidadeMaximaAbastecimento)) {
            System.out.println("Não há capacidade para mais Shampoo.");
            return false;
        }
        if (quantidade > capacidadeMaximaAbastecimento) {
            System.out.println("Diminua a quantidade adicionada.");
            return false;
        }
        System.out.println("Quantidade adicionada.");
        this.nivelReservatorioShampoo += quantidade;
        return true;
    }

    private boolean isLigada() {
        return ligada;
    }

    public boolean limparMaquina() {
        if (this.limpa) {
            System.out.println("A máquina já está limpa");
            return false;
        }
        if (this.nivelReservatorioAgua < 3 || this.nivelReservatorioShampoo < 1) {
            System.out.println("Cheque os reservatórios, quantidade insuficiente.");
            return false;
        }
        this.limpa = true;
        return true;
    }



}
