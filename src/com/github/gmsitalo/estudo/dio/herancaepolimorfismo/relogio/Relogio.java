package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.relogio;

public abstract class Relogio {
    private int hora, minuto, segundo;

    public Relogio(int hora, int minuto, int segundos) {
        this.setHora(hora);
        this.setMinuto(minuto);
        this.setSegundo(segundos);
    }

    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public int getSegundo() {
        return segundo;
    }

    public void setHora(int hora) {
        if (hora > 23 || hora < 0) {
            throw new IllegalArgumentException("Só é possível entre o período 00 e 23");
        }
        this.hora = hora;
    }

    public void setMinuto(int minuto) {
        if (minuto > 59 || minuto < 0) {
            throw new IllegalArgumentException("Só é possível entre o período 00 e 59");
        }
        this.minuto = minuto;
    }

    public void setSegundo(int segundo) {
        if (segundo > 59 || segundo < 0) {
            throw new IllegalArgumentException("Só é possível entre o período 00 e 59");
        }
        this.segundo = segundo;
    }
    public String retornarHora() {
        return String.format("%02d:%02d:%02d", this.getHora(), this.getMinuto(), this.getSegundo());
    }
    public void avancarMinuto() {
        if (this.minuto == 59) {
            this.minuto = 0;
            avancarHora();
        } else {
            this.minuto++;
        }
    }
    public void avancarSegundo() {
        if (this.segundo == 59) {
            this.segundo = 0;
            avancarMinuto();
        } else {
            this.segundo++;
        }
    }
    public void avancarHora() {
        this.hora = (this.hora + 1) % 24;
    }

    public abstract void importarHora(Relogio relogio);
}
