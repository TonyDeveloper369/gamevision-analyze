package analise.state;

import analise.evento.EventoTemporal;

import java.util.EnumMap;
import java.util.Map;

public class AnalisadorPartida {

    private final Map<TimeType, EstatisticasTime> estatisticas;

    private final Map<TimeType, MetricasAnaliticas> metricas;

    public AnalisadorPartida() {

        this.estatisticas =
                new EnumMap<>(TimeType.class);

        this.metricas =
                new EnumMap<>(TimeType.class);

        for (TimeType time : TimeType.values()) {

            estatisticas.put(
                    time,
                    new EstatisticasTime()
            );

            metricas.put(
                    time,
                    new MetricasAnaliticas()
            );
        }
    }

    public void processarEvento(
            EventoTemporal evento
    ) {

        if (evento == null) {
            return;
        }

        EstatisticasTime estatisticasTime =
                estatisticas.get(evento.time());

        estatisticasTime.processarEvento(evento);

        atualizarMetricas(
                evento,
                estatisticasTime
        );
    }

    private void atualizarMetricas(
            EventoTemporal evento,
            EstatisticasTime estatisticasTime
    ) {

        MetricasAnaliticas metricasTime =
                metricas.get(evento.time());

        double intensidade =
                evento.intensidade();

        metricasTime.atualizarMomentum(
                evento,
                intensidade * 0.85
        );

        metricasTime.atualizarPressaoOfensiva(
                evento,
                intensidade * 0.75
        );

        metricasTime.atualizarTendenciaGol(
                evento,
                intensidade * 0.92
        );

        metricasTime.atualizarDominancia(
                evento,
                intensidade * 0.65
        );
    }

    public MetricasAnaliticas
    obterMetricasPorTime(
            TimeType time
    ) {

        return metricas.get(time);
    }

    public EstatisticasTime
    obterEstatisticasPorTime(
            TimeType time
    ) {

        return estatisticas.get(time);
    }
}