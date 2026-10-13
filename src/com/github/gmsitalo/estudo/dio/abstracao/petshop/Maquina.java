package com.github.gmsitalo.estudo.dio.abstracao.petshop;

public class Maquina {
    private static final int CAPACIDADE_MAXIMA_AGUA = 30;
    private static final int CAPACIDADE_MAXIMA_SHAMPOO = 10;
    private static final int QUANTIDADE_ABASTECIMENTO = 2;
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
        if (!this.ligada) {
            System.out.println("O banho ainda não foi iniciado.");
            return false;
        }
        this.nivelReservatorioAgua -= 10;
        this.nivelReservatorioShampoo -= 2;
        this.pet.setLimpo(true);
        this.ligada = false;
        return true;
    }

    public boolean adicionarPet(Pet novoPet) {
        if (novoPet == null) {
            System.out.println("Pet inválido.");
            return false;
        }
        if(this.temPet()) {
            System.out.println("Já há um pet ná máquina.");
            return false;
        }
        if (!this.limpa) {
            System.out.println("A máquina está suja. Faça a limpeza antes de colocar outro pet.");
            return false;
        }
        if (novoPet.isLimpo()) {
            System.out.println("O pet já está limpo.");
            return false;
        }
        this.pet = novoPet;
        return true;
    }

    public boolean abastecerComAgua() {
        if (this.nivelReservatorioAgua > (CAPACIDADE_MAXIMA_AGUA - QUANTIDADE_ABASTECIMENTO)) {
            System.out.println("Não há capacidade para mais água.");
            return false;
        }
        System.out.println("Quantidade adicionada.");
        this.nivelReservatorioAgua += QUANTIDADE_ABASTECIMENTO;
        return true;
    }

    public boolean abastecerComShampoo() {
        if (this.nivelReservatorioShampoo > (CAPACIDADE_MAXIMA_SHAMPOO - QUANTIDADE_ABASTECIMENTO)) {
            System.out.println("Não há capacidade para mais Shampoo.");
            return false;
        }
        System.out.println("Quantidade adicionada.");
        this.nivelReservatorioShampoo += QUANTIDADE_ABASTECIMENTO;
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
        if (this.temPet()) {
            System.out.println("Não é possível limpar a máquina com um pet dentro.");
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
        this.nivelReservatorioAgua -= 3;
        this.nivelReservatorioShampoo -= 1;
        this.limpa = true;
        return true;
    }

    public int getNivelReservatorioShampoo() {
        return nivelReservatorioShampoo;
    }

    public int getNivelReservatorioAgua() {
        return nivelReservatorioAgua;
    }
}
