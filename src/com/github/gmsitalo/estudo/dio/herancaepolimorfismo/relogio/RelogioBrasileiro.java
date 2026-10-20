package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.relogio;

public class RelogioBrasileiro extends Relogio{

    public RelogioBrasileiro(int hora, int minuto, int segundos) {
        super(hora, minuto, segundos);
    }

    @Override
    public void importarHora(Relogio relogio) {
        if (relogio instanceof RelogioAmericano) {
            RelogioAmericano americano = (RelogioAmericano) relogio;
            int h = americano.getHora();

            if (americano.isAm()) {
                this.setHora(h == 12 ? 0 : h);
            } else {
                this.setHora(h == 12 ? 12 : h + 12);
            }
        } else {
            this.setHora(relogio.getHora());
        }
        this.setMinuto(relogio.getMinuto());
        this.setSegundo(relogio.getSegundo());
    }
}
