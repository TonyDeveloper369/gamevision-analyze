package application;

import analise.evento.EventoTemporal;
import analise.evento.TipoEvento;
import analise.orchestrator.AnaliseOrchestrator;
import analise.state.MetricasAnaliticas;
import analise.state.TimeType;

public class Main {

    public static void main(String[] args) {

        AnaliseOrchestrator orchestrator =
                new AnaliseOrchestrator();

        /*
         * =========================
         * EVENTOS MANDANTE
         * =========================
         */

        orchestrator.processarEvento(

                new EventoTemporal(

                        12,

                        TimeType.MANDANTE,

                        TipoEvento.ATAQUE_PERIGOSO,

                        normalizarIntensidade(
                                TipoEvento.ATAQUE_PERIGOSO
                        )
                )
        );

        orchestrator.processarEvento(

                new EventoTemporal(

                        13,

                        TimeType.MANDANTE,

                        TipoEvento.CHUTE_NO_GOL,

                        normalizarIntensidade(
                                TipoEvento.CHUTE_NO_GOL
                        )
                )
        );

        orchestrator.processarEvento(

                new EventoTemporal(

                        14,

                        TimeType.MANDANTE,

                        TipoEvento.ESCANTEIO,

                        normalizarIntensidade(
                                TipoEvento.ESCANTEIO
                        )
                )
        );

        /*
         * =========================
         * EVENTOS VISITANTE
         * =========================
         */

        orchestrator.processarEvento(

                new EventoTemporal(

                        15,

                        TimeType.VISITANTE,

                        TipoEvento.POSSE_BOLA,

                        0.62
                )
        );

        orchestrator.processarEvento(

                new EventoTemporal(

                        16,

                        TimeType.VISITANTE,

                        TipoEvento.DEFESA_GOLEIRO,

                        normalizarIntensidade(
                                TipoEvento.DEFESA_GOLEIRO
                        )
                )
        );

        /*
         * =========================
         * SNAPSHOT ANALITICO
         * =========================
         */

        MetricasAnaliticas metricasMandante =

                orchestrator
                        .getAnalisador()
                        .obterMetricasPorTime(
                                TimeType.MANDANTE
                        );

        System.out.println(
                "\n===== SNAPSHOT ANALITICO ====="
        );

        System.out.println(
                "Momentum: "
                        + metricasMandante.getValorMomentum()
        );

        System.out.println(
                "Tendencia Momentum: "
                        + metricasMandante.getTendenciaMomentum()
        );

        System.out.println(
                "Pressao Ofensiva: "
                        + metricasMandante.getValorPressaoOfensiva()
        );

        System.out.println(
                "Tendencia Pressao: "
                        + metricasMandante.getTendenciaPressaoOfensiva()
        );

        System.out.println(
                "Tendencia de Gol: "
                        + metricasMandante.getValorTendenciaGol()
        );

        System.out.println(
                "Dominancia: "
                        + metricasMandante.getValorDominancia()
        );
    }

    private static double normalizarIntensidade(
            TipoEvento tipoEvento
    ) {

        double scoreBruto =

                tipoEvento.getPesoImpacto()
                        *
                        tipoEvento.getCriticidade();
        return 1.0
                -
                Math.exp(
                        -scoreBruto / 3.5
                );
    }
}