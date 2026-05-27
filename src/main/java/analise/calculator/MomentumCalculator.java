package analise.calculator;

import analise.state.EstatisticasTime;
import analise.evento.EventoTemporal;
import java.util.List;

public class MomentumCalculator {

    private static final double PESO_ATAQUES_PERIGOSOS = 1.8;
    private static final double PESO_CHUTES_NO_GOL = 2.8;
    private static final double PESO_ESCANTEIOS = 1.2;

    private static final double MEIA_VIDA_MINUTOS = 5.0;
    private static final double LAMBDA_DECAY = Math.log(2.0) / MEIA_VIDA_MINUTOS;

    private static final double ESCALA_COMPRESSAO = 0.12;

    public double calcular(
            EstatisticasTime estatisticas,
            int minutoPartida
    ) {
        validarParametros(estatisticas, minutoPartida);

        double densidadeAtaques = calcularVolumeDecaido(
                estatisticas.getEventosAtaquesPerigosos(),
                minutoPartida
        );
        double densidadeChutes = calcularVolumeDecaido(
                estatisticas.getEventosChutesNoGol(),
                minutoPartida
        );
        double densidadeEscanteios = calcularVolumeDecaido(
                estatisticas.getEventosEscanteios(),
                minutoPartida
        );

        double intensidadeOfensiva = (densidadeAtaques * PESO_ATAQUES_PERIGOSOS)
                + (densidadeChutes * PESO_CHUTES_NO_GOL)
                + (densidadeEscanteios * PESO_ESCANTEIOS);

        return Math.tanh(intensidadeOfensiva * ESCALA_COMPRESSAO);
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

            EventoTemporal evento = eventos.get(i);
            int deltaT = minutoAtual - evento.minuto();

            if (deltaT < 0) continue;

            double fatorDecaimento = Math.exp(-LAMBDA_DECAY * deltaT);

            if (fatorDecaimento < 0.001) break;

            // Agora inclui a intensidade do evento
            volumeAcumulado += evento.intensidade() * fatorDecaimento;
        }

        return volumeAcumulado;
    }

    private void validarParametros(
            EstatisticasTime estatisticas,
            int minutoPartida
    ) {
        if (estatisticas == null) {
            throw new IllegalArgumentException("Estatísticas não podem ser nulas.");
        }
        if (minutoPartida < 0) {
            throw new IllegalArgumentException("Minuto da partida inválido.");
        }
    }
}