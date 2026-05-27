package analise.evento;

import analise.state.TimeType;

public record EventoTemporal(
        int minuto,
        TimeType time,
        TipoEvento tipoEvento,
        double intensidade
) {
    public EventoTemporal {
        if (minuto < 0) {
            throw new IllegalArgumentException(
                    "O indice cronologico do evento temporal nao pode ser negativo."
            );
        }
        if (intensidade < 0.0 || intensidade > 1.0) {
            throw new IllegalArgumentException(
                    "A intensidade deve estar no intervalo [0.0, 1.0]"
            );
        }
        if (tipoEvento == null) {
            throw new IllegalArgumentException("Tipo de evento nao pode ser null");
        }
        if (time == null) {
            throw new IllegalArgumentException("Time nao pode ser null");
        }
    }
}
