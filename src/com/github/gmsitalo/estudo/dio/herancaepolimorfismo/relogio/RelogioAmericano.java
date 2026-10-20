package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.relogio;

public class RelogioAmericano extends Relogio{
    private boolean am;

    public RelogioAmericano(int hora, int minuto, int segundo, boolean am) {
        super(1, minuto, segundo);
        this.setHora(hora);
        this.am = am;
    }
    @Override
    public void setHora(int hora) {
        if (hora > 12 || hora < 1) {
            throw new IllegalArgumentException("Só é possível entre o período 00 e 12");
        }
        super.setHora(hora);
    }
    @Override
    public String retornarHora() {
        String amPm = this.am ? "AM" : "PM";
        return String.format("%02d:%02d:%02d%s", this.getHora(), this.getMinuto(), this.getSegundo(), amPm);
    }

    public boolean isAm() {
        return am;
    }

    public void setAm(boolean am) {
        this.am = am;
    }
    @Override
    public void avancarHora() {
        if (this.getHora() == 11) {
            super.setHora(12);
            this.am = !this.am;
        } else if (this.getHora() == 12) {
            super.setHora(1);
        } else {
            super.setHora(this.getHora() + 1);
        }
    }


    @Override
    public void importarHora(Relogio relogio){
        if(relogio == null) {
            throw new NullPointerException("Relógio não pode ser nulo");
        }
        if (relogio instanceof RelogioAmericano) {
            this.setHora(relogio.getHora());
            this.setAm(((RelogioAmericano) relogio).isAm());
        } else {
            int h = relogio.getHora();
            this.setAm(h < 12);
            int hora12 = h % 12;
            this.setHora(hora12 == 0 ? 12 : hora12);
        }
        this.setMinuto(relogio.getMinuto());
        this.setSegundo(relogio.getSegundo());
    }
}
