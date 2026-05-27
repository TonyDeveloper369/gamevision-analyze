package analise.state;

import analise.evento.EventoTemporal;

public class PosseBola {

    private double valorBruto;
    private double valorNormalizado;
    private static final double ALPHA_SUAVIZACAO = 0.20;
    private boolean inicializada;

    public PosseBola() {
        this.valorBruto = 50.0;
        this.valorNormalizado = 0.5;
        this.inicializada = false;
    }

    public void atualizar(EventoTemporal evento) {
        double novaPosse = evento.intensidade() * 100.0; // intensidade no intervalo [0,1]
        if (!inicializada) {
            this.valorBruto = novaPosse;
            this.valorNormalizado = novaPosse / 100.0;
            this.inicializada = true;
            return;
        }

        this.valorBruto = (ALPHA_SUAVIZACAO * novaPosse) + ((1.0 - ALPHA_SUAVIZACAO) * this.valorBruto);
        this.valorNormalizado = clamp(valorBruto / 100.0, 0.0, 1.0);
    }

    public double getPosse() {
        return valorBruto;
    }

    public double getPosseNormalizada() {
        return valorNormalizado;
    }

    private static double clamp(double valor, double min, double max) {
        return Math.max(min, Math.min(max, valor));
    }
}