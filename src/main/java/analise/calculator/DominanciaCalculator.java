package analise.calculator;

import analise.state.MetricasAnaliticas;

public class DominanciaCalculator {

    private static final double ALPHA_MOMENTUM = 0.85;

    private static final double BETA_PRESSAO = 1.15;

    private static final double WEIGHT_ESTADO = 0.70;

    private static final double WEIGHT_PERSISTENCIA = 0.30;

    private static final double LAMBDA_ESTABILIZACAO = 0.065;

    private static final double ESCALA_LOGISTICA = 5.5;

    private static final double CENTRO_EQUILIBRIO = 0.50;

    public double calcular(
            MetricasAnaliticas metricas,
            int minutoPartida
    ) {

        if (metricas == null) {
            return CENTRO_EQUILIBRIO;
        }

        double momentum =
                clamp(
                        metricas.getValorMomentum(),
                        0.0,
                        1.0
                );

        double pressao =
                clamp(
                        metricas.getValorPressaoOfensiva(),
                        0.0,
                        1.0
                );

        double intensidadeEstado =
                (
                        (Math.pow(momentum, ALPHA_MOMENTUM) * 0.55)
                                +
                                (Math.pow(pressao, BETA_PRESSAO) * 0.45)
                );

        double persistencia =
                calcularPersistenciaSustentada(
                        metricas
                );

        double scoreBruto =
                (intensidadeEstado * WEIGHT_ESTADO)
                        +
                        (persistencia * WEIGHT_PERSISTENCIA);

        double fatorTemporal =
                1.0
                        - Math.exp(
                        -LAMBDA_ESTABILIZACAO
                                * minutoPartida
                );

        double scoreContextual =
                CENTRO_EQUILIBRIO
                        +
                        (
                                (scoreBruto - CENTRO_EQUILIBRIO)
                                        * fatorTemporal
                        );

        return normalizarParaEspacoProbabilistico(
                scoreContextual
        );
    }

    private double calcularPersistenciaSustentada(
            MetricasAnaliticas metricas
    ) {

        double tendMomentum =
                metricas.getTendenciaMomentum();

        double tendPressao =
                metricas.getTendenciaPressaoOfensiva();

        double persistenciaMomentum =
                softplus(tendMomentum);

        double persistenciaPressao =
                softplus(tendPressao);

        double persistenciaMedia =
                (
                        persistenciaMomentum
                                +
                                persistenciaPressao
                ) / 2.0;

        return Math.tanh(
                persistenciaMedia
        );
    }

    private double softplus(
            double x
    ) {

        if (x > 20.0) {
            return x;
        }

        return Math.log1p(
                Math.exp(x)
        );
    }

    private double normalizarParaEspacoProbabilistico(
            double score
    ) {

        return 1.0
                /
                (
                        1.0
                                +
                                Math.exp(
                                        -ESCALA_LOGISTICA
                                                *
                                                (
                                                        score
                                                                -
                                                                CENTRO_EQUILIBRIO
                                                )
                                )
                );
    }

    private double clamp(
            double valor,
            double min,
            double max
    ) {

        return Math.max(
                min,
                Math.min(
                        max,
                        valor
                )
        );
    }
}