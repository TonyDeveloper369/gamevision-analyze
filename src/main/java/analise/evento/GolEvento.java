package analise.evento;

import analise.state.TimeType;
public record GolEvento(TimeType time, int minuto) {
    public GolEvento {
        if (time == null) {
            throw new IllegalArgumentException("A identidade do time marcador nao pode ser nula.");
        }
        if (minuto < 0) {
            throw new IllegalArgumentException("O cronometro do gol nao pode registrar minutos negativos.");
        }
    }
}
