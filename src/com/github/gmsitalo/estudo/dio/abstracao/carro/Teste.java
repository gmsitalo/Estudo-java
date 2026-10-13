package com.github.gmsitalo.estudo.dio.abstracao.carro;

public class Teste {
    public static void main(String[] args) {
        Carro carro = new Carro();

        System.out.println("=== TESTE 1: TENTAR AÇÕES COM O CARRO DESLIGADO ===");
        carro.acelerar();
        carro.avancarMarcha();
        carro.virar("direita");

        System.out.println("\n=== TESTE 2: LIGAR O CARRO E ACELERAR EM PONTO MORTO ===");
        carro.ligar();
        carro.ligar(); // Teste de ligar novamente
        carro.acelerar(); // Não pode acelerar em ponto morto

        System.out.println("\n=== TESTE 3: ENGATAR 1ª MARCHA E ACELERAR ATÉ O LIMITE ===");
        carro.avancarMarcha(); // Engata 1ª marcha
        for (int i = 0; i < 20; i++) {
            carro.acelerar();
        }
        carro.verificarVelocidade(); // Deve estar a 20 km/h
        carro.acelerar(); // Deve bloquear: limite da 1ª marcha atingido

        System.out.println("\n=== TESTE 4: TESTAR A FUNÇÃO DE VIRAR ===");
        carro.virar("esquerda"); // Válido (entre 1 e 40 km/h)

        System.out.println("\n=== TESTE 5: SUBIR MARCHAS E ACELERAR ATÉ 45 KM/H ===");
        carro.avancarMarcha(); // Engata 2ª marcha
        for (int i = 0; i < 20; i++) {
            carro.acelerar(); // Acelera até 40 km/h
        }
        carro.avancarMarcha(); // Engata 3ª marcha
        for (int i = 0; i < 5; i++) {
            carro.acelerar(); // Acelera até 45 km/h
        }
        carro.verificarVelocidade(); // 45 km/h
        carro.virar("direita"); // Deve bloquear: acima de 40 km/h

        System.out.println("\n=== TESTE 6: TENTAR DESLIGAR EM MOVIMENTO ===");
        carro.desligar(); // Deve bloquear: carro em movimento e engatado

        System.out.println("\n=== TESTE 7: FREAR E REDUZIR MARCHAS ===");
        // Reduzir marcha com velocidade alta deve falhar
        carro.reduzirMarcha(); // Deve bloquear: precisa desacelerar até 40 km/h para entrar na 2ª

        // Desacelera de 45 para 40 km/h
        for (int i = 0; i < 5; i++) {
            carro.desacelerar();
        }
        carro.reduzirMarcha(); // Agora entra na 2ª marcha com sucesso

        // Desacelera de 40 para 20 km/h
        for (int i = 0; i < 20; i++) {
            carro.desacelerar();
        }
        carro.reduzirMarcha(); // Agora entra na 1ª marcha

        // Desacelera até parar totalmente (0 km/h)
        for (int i = 0; i < 20; i++) {
            carro.desacelerar();
        }
        carro.desacelerar(); // Já está a 0 km/h
        carro.verificarVelocidade();

        System.out.println("\n=== TESTE 8: COLOCAR EM PONTO MORTO E DESLIGAR ===");
        carro.desligar(); // Deve bloquear: velocidade está 0, mas ainda está em 1ª marcha
        carro.reduzirMarcha(); // Coloca em ponto morto (marcha 0)
        carro.desligar(); // Desliga com sucesso!
        carro.desligar(); // Aviso de que já está desligado
    }
}
