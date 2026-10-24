package com.github.gmsitalo.estudo.dio.interfaceselambda.mensageiro;

public class SMS implements Mensageiro {

    @Override
    public String enviarMensagem(Mensagem mensagem) {
        return "SMS: "+mensagem.mensagemMKT();
    }
}
