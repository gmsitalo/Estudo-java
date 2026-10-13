package com.github.gmsitalo.estudo.dio.abstracao.petshop;

public class Main {
    public static void main(String[] args) {
        Maquina maquina = new Maquina(30,10);
        Pet neguinho = new Pet("neguinho", 12, false);
        Pet mel = new Pet("mel", 12, true);
        Pet azulao = new Pet("azulão", 12, false);

        System.out.println(neguinho.isLimpo());
        maquina.adicionarPet(neguinho);
        maquina.darBanho();
        maquina.adicionarPet(neguinho);
        maquina.darBanho();
        maquina.darBanho();
        maquina.finalizarBanho();
        maquina.finalizarBanho();
        System.out.println(neguinho.isLimpo());
        maquina.limparMaquina();
        maquina.limparMaquina();
        maquina.adicionarPet(mel);
        maquina.adicionarPet(azulao);
        maquina.retirarPet();
        System.out.println(azulao.isLimpo());
        maquina.adicionarPet(azulao);
        maquina.darBanho();

    }
}
