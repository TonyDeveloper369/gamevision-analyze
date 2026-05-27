package analise.state;

public class MetricaDinamica {

    private double valor;
    private double tendencia;
    private double valorAnterior;
    private static final double ALPHA = 0.35;
    private static final double BETA = 0.25;
    private boolean inicializada;

    public MetricaDinamica() {
        this.valor = 0.0;
        this.valorAnterior = 0.0;
        this.tendencia = 0.0;
        this.inicializada = false;
    }

    public void atualizar(double novoValor) {
        novoValor = clamp(novoValor, 0.0, 1.0);
        if (!inicializada) {
            this.valor = novoValor;
            this.valorAnterior = novoValor;
            this.tendencia = 0.0;
            this.inicializada = true;
            return;
        }
        this.valorAnterior = this.valor;
        double nivelCalculado = ALPHA * novoValor + (1 - ALPHA) * (valorAnterior + tendencia);
        double tendenciaCalculada = BETA * (nivelCalculado - valorAnterior) + (1 - BETA) * tendencia;
        this.valor = clamp(nivelCalculado, 0.0, 1.0);
        this.tendencia = tendenciaCalculada;
    }

    public double getValor() {
        return valor;
    }

    public double getTendencia() {
        return tendencia;
    }

    public boolean estaAcelerando() {
        return tendencia > 1E-5;
    }

    public boolean estaDesacelerando() {
        return tendencia < -1E-5;
    }

    private static double clamp(double valor, double min, double max) {
        return Math.max(min, Math.min(max, valor));
    }
}