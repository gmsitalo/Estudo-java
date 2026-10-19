package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.relogio;

public abstract class Relogio {
    private int hora, minuto, segundo;

    public Relogio(int hora, int minuto, int segundos) {
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundos;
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

    public void setHora() {
        if (this.hora == 23) {
            this.hora = 0;
            return;
        }
        this.hora++;
    }

    public void setMinuto() {
        if (this.minuto == 59) {
            this.minuto = 0;
            this.setHora();
            return;
        }
        this.minuto++;
    }

    public void setSegundo() {
        if (this.segundo == 59) {
            this.segundo = 0;
            this.setMinuto();
            return;
        }
        this.segundo++;
    }
    public String retornarHora() {
        return this.hora +":"+this.minuto+":"+this.segundo;
    }
}
