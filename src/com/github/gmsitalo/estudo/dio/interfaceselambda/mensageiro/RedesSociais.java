package com.github.gmsitalo.estudo.dio.interfaceselambda.mensageiro;

public class RedesSociais implements Mensageiro {

    @Override
    public String enviarMensagem(Mensagem mensagem) {
        return "Redes Sociais: "+mensagem.mensagemMKT();
    }
}
