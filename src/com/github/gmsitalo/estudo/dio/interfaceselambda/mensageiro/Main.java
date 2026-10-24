package com.github.gmsitalo.estudo.dio.interfaceselambda.mensageiro;

import java.util.Scanner;

public class Main {
    private final static Scanner entradaTeclado = new Scanner(System.in);

    public static void main(String[] args) {
            int opcao;
            Mensagem msgEnvio = null;
            do {
                exibirMenu();
                opcao = entradaTeclado.nextInt();
                entradaTeclado.nextLine();
                switch (opcao) {
                    case 1 -> msgEnvio = receberMensagem();
                    case 2 -> processarEnvio(msgEnvio, msg -> new SMS().enviarMensagem(msg));
                    case 3 -> processarEnvio(msgEnvio, msg -> new WhatsApp().enviarMensagem(msg));
                    case 4 -> processarEnvio(msgEnvio, msg -> new RedesSociais().enviarMensagem(msg));
                    case 5 -> processarEnvio(msgEnvio, msg -> new Email().enviarMensagem(msg));
                    case 0 -> System.out.println("Encerrando o sistema...");
                    default -> System.out.println("Opção inválida! Tente novamente.");
                }

            }while (opcao != 0);
        entradaTeclado.close();
    }
    private static void processarEnvio(Mensagem msg, Mensageiro meio) {
        if (msg == null) {
            System.out.println("Escreva uma mensagem primeiro (Opção 1)!");
            return;
        }
        System.out.println("Enviado com sucesso -> " + meio.enviarMensagem(msg));
    }
    private static void exibirMenu() {
        System.out.println("\n=== Sistema DE Envio de Mensagem de MKT ===");
        System.out.println("1. Escrever nova Mensagem");
        System.out.println("2. Enviar via SMS.");
        System.out.println("3. Enviar via WhatsApp.");
        System.out.println("4. Enviar via Redes Sociais.");
        System.out.println("5. Enviar via Email.");
        System.out.println("0. Sair.");
        System.out.print("Escolha uma opção: ");
    }

    private static Mensagem receberMensagem() {
        System.out.print("Digite a mensagem de marketing: ");
        String mensagemMarketing = entradaTeclado.nextLine();

        return new Mensagem(mensagemMarketing);
    }
}
