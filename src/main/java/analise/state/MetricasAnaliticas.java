package analise.state;

import analise.evento.EventoTemporal;

public class MetricasAnaliticas {

    private final MetricaDinamica momentum;
    private final MetricaDinamica pressaoOfensiva;
    private final MetricaDinamica tendenciaGol;
    private final MetricaDinamica dominancia;

    public MetricasAnaliticas() {
        this.momentum = new MetricaDinamica();
        this.pressaoOfensiva = new MetricaDinamica();
        this.tendenciaGol = new MetricaDinamica();
        this.dominancia = new MetricaDinamica();
    }

    public void atualizarMomentum(EventoTemporal evento, double valorCalculado) {
        momentum.atualizar(valorCalculado);
    }

    public void atualizarPressaoOfensiva(EventoTemporal evento, double valorCalculado) {
        pressaoOfensiva.atualizar(valorCalculado);
    }

    public void atualizarTendenciaGol(EventoTemporal evento, double valorCalculado) {
        tendenciaGol.atualizar(valorCalculado);
    }

    public void atualizarDominancia(EventoTemporal evento, double valorCalculado) {
        dominancia.atualizar(valorCalculado);
    }

    public double getValorMomentum() { return momentum.getValor(); }
    public double getTendenciaMomentum() { return momentum.getTendencia(); }
    public boolean momentumEstaAcelerando() { return momentum.estaAcelerando(); }

    public double getValorPressaoOfensiva() { return pressaoOfensiva.getValor(); }
    public double getTendenciaPressaoOfensiva() { return pressaoOfensiva.getTendencia(); }
    public boolean pressaoEstaAcelerando() { return pressaoOfensiva.estaAcelerando(); }

    public double getValorTendenciaGol() { return tendenciaGol.getValor(); }
    public double getTendenciaGol() { return tendenciaGol.getTendencia(); }
    public boolean tendenciaGolEstaAcelerando() { return tendenciaGol.estaAcelerando(); }

    public double getValorDominancia() { return dominancia.getValor(); }
    public double getTendenciaDominancia() { return dominancia.getTendencia(); }
    public boolean dominanciaEstaAcelerando() { return dominancia.estaAcelerando(); }
}