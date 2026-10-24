package com.github.gmsitalo.estudo.dio.interfaceselambda.mensageiro;

public class WhatsApp implements Mensageiro {
    @Override
    public String enviarMensagem(Mensagem mensagem) {
        return "WhatsApp: "+mensagem.mensagemMKT();
    }
}
