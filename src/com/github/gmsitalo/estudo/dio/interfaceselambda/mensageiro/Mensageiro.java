package com.github.gmsitalo.estudo.dio.interfaceselambda.mensageiro;

@FunctionalInterface
public interface Mensageiro {
    String enviarMensagem(Mensagem mensagem);
}
