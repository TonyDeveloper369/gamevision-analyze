package analise.state;

public class MetricaAnalitica {

    private double valor;
    private double valorAnterior;
    private double tendencia;
    private static final double ALPHA_NIVEL = 0.35;
    private static final double BETA_TENDENCIA = 0.25;
    private boolean inicializada;

    public MetricaAnalitica() {
        this.valor = 0.0;
        this.valorAnterior = 0.0;
        this.tendencia = 0.0;
        this.inicializada = false;
    }

    public void atualizar(double novoValor) {

        double valorTratado = clamp(novoValor, 0.0, 1.0);

        if (!inicializada) {
            this.valor = valorTratado;
            this.valorAnterior = valorTratado;
            this.tendencia = 0.0;
            this.inicializada = true;
            return;
        }

        this.valorAnterior = this.valor;

        double nivelCalculado = (ALPHA_NIVEL * valorTratado)
                + ((1.0 - ALPHA_NIVEL) * (this.valorAnterior + this.tendencia));

        double tendenciaCalculada = (BETA_TENDENCIA * (nivelCalculado - this.valorAnterior))
                + ((1.0 - BETA_TENDENCIA) * this.tendencia);

        this.valor = clamp(nivelCalculado, 0.0, 1.0);
        this.tendencia = tendenciaCalculada;
    }

    public double getValor() {
        return this.valor;
    }

    public double getValorAnterior() {
        return this.valorAnterior;
    }

    public double getTendencia() {
        return this.tendencia;
    }

    public boolean estaAcelerando() {
        return this.tendencia > 1E-5;
    }

    public boolean estaDesacelerando() {
        return this.tendencia < -1E-5;
    }

    private static double clamp(double valor, double min, double max) {
        return Math.max(min, Math.min(max, valor));
    }
}