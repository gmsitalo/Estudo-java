package com.github.gmsitalo.estudo.dio.interfaceselambda.mensageiro;

public class Email implements Mensageiro{

    @Override
    public String enviarMensagem(Mensagem mensagem) {
        return "Email: "+mensagem.mensagemMKT();
    }
}
