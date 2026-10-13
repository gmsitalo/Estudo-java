package com.github.gmsitalo.estudo.dio.abstracao.carro;

public class Carro {
    private int velocidade, marcha;
    private boolean estaLigado;

    public Carro() {
        this.velocidade = 0;
        this.estaLigado = false;
    }
    public void ligar() {
        if (estaLigado) {
            System.out.println("O carro já está ligado.");
            return;
        }
        this.estaLigado = true;
    }

    public void desligar() {
        if (!this.estaLigado) {
            System.out.println("O carro já está desligado.");
            return;
        }
        if (this.velocidade > 0) {
            System.out.println("Pare o carro completamente (0 km/h) antes de desligar.");
            return;
        }
        if (this.marcha != 0) {
            System.out.println("Engate o ponto morto antes de desligar.");
            return;
        }

        this.estaLigado = false;
        System.out.println("Carro desligado com sucesso.");
    }

    public void avancarMarcha() {
        if (!this.estaLigado) {
            System.out.println("Carro desligado! Ligue o carro primeiro.");
            return;
        }
        if (this.marcha < 6) {
            this.marcha++;
        } else {
            System.out.println("Marcha limite alcançada");
        }
    }

    public void reduzirMarcha() {
        if (!this.estaLigado) {
            System.out.println("Carro desligado! Ligue o carro primeiro.");
            return;
        }

        if (this.marcha == 0) {
            System.out.println("O carro já está em ponto morto.");
            return;
        }
        // Para descer de marcha, a velocidade precisa estar no teto da marcha anterior, informação deduzida(não ficou claro na atividade)
        if (this.marcha == 2 && this.velocidade > 20) {
            System.out.println("Desacelere para até 20 km/h antes de engatar a 1ª marcha.");
        } else if (this.marcha == 3 && this.velocidade > 40) {
            System.out.println("Desacelere para até 40 km/h antes de engatar a 2ª marcha.");
        } else if (this.marcha == 4 && this.velocidade > 60) {
            System.out.println("Desacelere para até 60 km/h antes de engatar a 3ª marcha.");
        } else if (this.marcha == 5 && this.velocidade > 80) {
            System.out.println("Desacelere para até 80 km/h antes de engatar a 4ª marcha.");
        } else if (this.marcha == 6 && this.velocidade > 100) {
            System.out.println("Desacelere para até 100 km/h antes de engatar a 5ª marcha.");
        } else {
            this.marcha--;
            System.out.println("Marcha reduzida para: " + (this.marcha == 0 ? "Ponto Morto" : this.marcha));
        }
    }
    public void acelerar() {
        if (!this.estaLigado) {
            System.out.println("Carro desligado! Ligue o carro primeiro.");
            return;
        }
        if (this.marcha == 0) {
            System.out.println("Não é possível acelerar em ponto morto");
            return;
        } else  if (this.marcha == 1 && velocidade < 20) {
            velocidade++;
            System.out.println("Velocidade aumentada para: " + this.velocidade + " km/h");
        } else if (this.marcha == 2 && velocidade < 40) {
            velocidade++;
            System.out.println("Velocidade aumentada para: " + this.velocidade + " km/h");
        } else  if (this.marcha == 3 && velocidade < 60) {
            velocidade++;
            System.out.println("Velocidade aumentada para: " + this.velocidade + " km/h");
        } else  if (this.marcha == 4 && velocidade < 80) {
            velocidade++;
            System.out.println("Velocidade aumentada para: " + this.velocidade + " km/h");
        } else  if (this.marcha == 5 && velocidade < 100) {
            velocidade++;
            System.out.println("Velocidade aumentada para: " + this.velocidade + " km/h");
        } else  if (this.marcha == 6 && velocidade < 120) {
            velocidade++;
            System.out.println("Velocidade aumentada para: " + this.velocidade + " km/h");
        } else {
            System.out.println("Velocidade limite alcançada");
        }
    }

    public void desacelerar() {
        if (!this.estaLigado) {
            System.out.println("Carro desligado! Ligue o carro primeiro.");
            return;
        }
        if (this.velocidade == 0) {
            System.out.println("Velocidade mínima alcançada.");
            return;
        }
        velocidade--;
        System.out.println("Velocidade reduzida para: " + this.velocidade + " km/h");
    }

    public void virar(String direcao) {
        if (!this.estaLigado) {
            System.out.println("Carro desligado! Ligue o carro primeiro.");
            return;
        }

        if (this.velocidade >= 1 && this.velocidade <= 40) {
            System.out.println("Virando para a " + direcao);
        } else {
            System.out.println("Só é possível virar entre 1 km/h e 40 km/h. Velocidade atual: " + this.velocidade + " km/h");
        }
    }
    public int verificarVelocidade() {
        System.out.println("Velocidade atual: " + this.velocidade + " km/h");
        return this.velocidade;
    }
}
