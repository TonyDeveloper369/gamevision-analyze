package analise.calculator;

import analise.state.MetricasAnaliticas;

public class TendenciaGolCalculator {

    private static final double ALPHA_MOMENTUM = 1.35;
    private static final double BETA_PRESSAO = 1.15;
    private static final double ESCALA_INTENSIDADE = 1.65;

    private static final double MAX_VULNERABILIDADE_FADIGA = 0.15;
    private static final double DECAY_EXAUSTAO = 0.022;

    public double calcular(MetricasAnaliticas metricas, int minutoPartida) {
        if (metricas == null) {
            return 0.0;
        }

        double momentum = clamp(metricas.getValorMomentum(), 0.0, 1.0);
        double pressao = clamp(metricas.getValorPressaoOfensiva(), 0.0, 1.0);

        if (momentum <= 0.001 && pressao <= 0.001) {
            return 0.0;
        }

        double sinergiaOfensiva = Math.pow(momentum, ALPHA_MOMENTUM)
                * Math.pow(pressao, BETA_PRESSAO);

        double fatorFadiga = calcularFatorFadigaDefensiva(minutoPartida, pressao);

        double lambdaIntensidade = sinergiaOfensiva * fatorFadiga * ESCALA_INTENSIDADE;

        return transformarParaProbabilidadePoisson(lambdaIntensidade);
    }

    private double calcularFatorFadigaDefensiva(int minutoPartida, double pressaoAtual) {
        if (minutoPartida < 0) {
            return 1.0;
        }
        double multiplicadorEstresse = 1.0 + (pressaoAtual * 0.5);
        double expoenteFadiga = -DECAY_EXAUSTAO * minutoPartida * multiplicadorEstresse;
        return 1.0 + (MAX_VULNERABILIDADE_FADIGA * (1.0 - Math.exp(expoenteFadiga)));
    }

    private double transformarParaProbabilidadePoisson(double lambda) {
        return 1.0 - Math.exp(-lambda);
    }

    private static double clamp(double valor, double min, double max) {
        return Math.max(min, Math.min(max, valor));
    }
}