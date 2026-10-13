package com.github.gmsitalo.estudo.dio.abstracao.petshop;

public class Maquina {
    private static final int capacidadeReservatorioAgua = 30;
    private static final int capacidadeReservatorioShampoo = 10;
    private static final int capacidadeMaximaAbastecimento = 2;
    private int nivelReservatorioAgua, nivelReservatorioShampoo;
    private boolean limpa, ligada;
    private Pet pet;

    public Maquina(int nivelReservatorioAgua, int nivelReservatorioShampoo) {
        this.nivelReservatorioAgua = nivelReservatorioAgua;
        this.nivelReservatorioShampoo = nivelReservatorioShampoo;
        this.limpa = true;
    }


    public boolean temPet() {
        return this.pet != null;
    }
    private boolean taLimpa() {
        return limpa;
    }
    public boolean darBanho() {
        if (!this.temPet()) {
            System.out.println("Não há um pet ná máquina.");
            return false;
        }
        if (this.isLigada()) {
            System.out.println("A máquina já está ligada.");
            return false;
        }
        if (!this.limpa) {
            System.out.println("Limpe a máquina.");
            return false;
        }
        if (this.nivelReservatorioAgua < 10 || this.nivelReservatorioShampoo < 2) {
            System.out.println("Cheque os reservatórios, quantidade insuficiente.");
            return false;
        }
        this.ligada = true;
        System.out.println("Banho iniciado.");
        return true;
    }

    public boolean retirarPet() {
        if (!this.temPet()) {
            System.out.println("Não há pet na maquina");
            return false;
        }
        if (!this.pet.isLimpo()) {
            this.limpa = false;
            this.pet = null;
            this.ligada = false;
            return true;
        }
        this.pet = null;
        return true;
    }

    public boolean finalizarBanho () {
        if(!this.temPet()) {
            System.out.println("Não há pets no banho.");
            return false;
        }
        this.pet.setLimpo(true);
        this.retirarPet();
        this.nivelReservatorioAgua -= 10;
        this.nivelReservatorioShampoo -= 2;
        this.ligada = false;
        return true;
    }

    public boolean adicionarPet(Pet novoPet) {
        if(this.temPet()) {
            System.out.println("Já há um pet ná máquina.");
            return false;
        }
        if (novoPet.isLimpo()) {
            System.out.println("O pet já está limpo.");
            return false;
        }
        this.pet = novoPet;
        return true;
    }

    public boolean abastecerComAgua(int quantidade) {
        if (this.nivelReservatorioAgua > (capacidadeReservatorioAgua - capacidadeMaximaAbastecimento)) {
            System.out.println("Não há capacidade para mais água.");
            return false;
        }
        if (quantidade > capacidadeMaximaAbastecimento) {
            System.out.println("Diminua a quantidade que será adicionada.");
            return false;
        }
        System.out.println("Quantidade adicionada.");
        this.nivelReservatorioAgua += quantidade;
        return true;
    }

    public boolean abastecerComShampoo(int quantidade) {
        if (this.nivelReservatorioAgua > (capacidadeReservatorioShampoo - capacidadeMaximaAbastecimento)) {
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
        return this.ligada;
    }
    private boolean isLimpa() { return this.limpa; }

    public boolean limparMaquina() {
        if (this.isLigada()) {
            System.out.println("A máquina está ligada.");
            return false;
        }
        if (this.isLimpa()) {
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
