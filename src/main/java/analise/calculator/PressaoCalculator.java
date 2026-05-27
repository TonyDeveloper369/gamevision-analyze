package analise.calculator;

import analise.evento.EventoTemporal;
import analise.state.EstatisticasTime;

import java.util.List;

public class PressaoCalculator {

    private static final double PESO_ATAQUES = 2.2;

    private static final double PESO_CHUTES = 3.5;

    private static final double PESO_ESCANTEIOS = 1.4;

    private static final double COEFICIENTE_INERCIA = 1.5;

    private static final double MEIA_VIDA_MINUTOS = 12.0;

    private static final double LAMBDA_DECAY =
            Math.log(2.0) / MEIA_VIDA_MINUTOS;

    private static final double INCLINACAO_SIGMOIDE = 0.35;

    private static final double PONTO_INFLEXAO_X0 = 6.0;

    public double calcular(
            EstatisticasTime estatisticas,
            int minutoPartida
    ) {

        validarParametros(
                estatisticas,
                minutoPartida
        );

        double densidadeAtaques =
                calcularVolumeDecaido(
                        estatisticas
                                .getEventosAtaquesPerigosos(),
                        minutoPartida
                );

        double densidadeChutes =
                calcularVolumeDecaido(
                        estatisticas
                                .getEventosChutesNoGol(),
                        minutoPartida
                );

        double densidadeEscanteios =
                calcularVolumeDecaido(
                        estatisticas
                                .getEventosEscanteios(),
                        minutoPartida
                );

        double cargaSustentadaBruta =
                (densidadeAtaques * PESO_ATAQUES)
                        + (densidadeChutes * PESO_CHUTES)
                        + (densidadeEscanteios * PESO_ESCANTEIOS);

        double persistenciaInercial =
                calcularInerciaFluxo(
                        densidadeAtaques,
                        densidadeChutes
                );

        double scoreEstresseDefensivo =
                cargaSustentadaBruta
                        + (persistenciaInercial
                        * COEFICIENTE_INERCIA);

        return aplicarNormalizacaoLogistica(
                scoreEstresseDefensivo
        );
    }

    private double calcularInerciaFluxo(
            double densidadeAtaques,
            double densidadeChutes
    ) {

        return Math.sqrt(
                densidadeAtaques
                        * densidadeChutes
        );
    }

    private double calcularVolumeDecaido(
            List<EventoTemporal> eventos,
            int minutoAtual
    ) {

        if (eventos == null || eventos.isEmpty()) {
            return 0.0;
        }

        double volumeAcumulado = 0.0;

        for (int i = eventos.size() - 1; i >= 0; i--) {

            EventoTemporal evento =
                    eventos.get(i);

            int deltaT =
                    minutoAtual
                            - evento.minuto();

            if (deltaT < 0) {
                continue;
            }

            double fatorDecaimento =
                    Math.exp(
                            -LAMBDA_DECAY
                                    * deltaT
                    );

            if (fatorDecaimento < 0.005) {
                break;
            }

            volumeAcumulado +=
                    evento.intensidade()
                            * fatorDecaimento;
        }

        return volumeAcumulado;
    }

    private double aplicarNormalizacaoLogistica(
            double score
    ) {

        if (score <= 0.0) {
            return 0.0;
        }

        double fX =
                1.0
                        / (1.0
                        + Math.exp(
                        -INCLINACAO_SIGMOIDE
                                * (score - PONTO_INFLEXAO_X0)
                ));

        double offsetZero =
                1.0
                        / (1.0
                        + Math.exp(
                        INCLINACAO_SIGMOIDE
                                * PONTO_INFLEXAO_X0
                ));

        return clamp(
                (fX - offsetZero)
                        / (1.0 - offsetZero),
                0.0,
                1.0
        );
    }

    private double clamp(
            double valor,
            double min,
            double max
    ) {

        return Math.max(
                min,
                Math.min(max, valor)
        );
    }

    private void validarParametros(
            EstatisticasTime estatisticas,
            int minutoPartida
    ) {

        if (estatisticas == null) {

            throw new IllegalArgumentException(
                    "Estatisticas nao podem ser nulas."
            );
        }

        if (minutoPartida < 0) {

            throw new IllegalArgumentException(
                    "Minuto invalido."
            );
        }
    }
}
