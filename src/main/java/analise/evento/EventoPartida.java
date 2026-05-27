package analise.evento;

import analise.state.TimeType;

public class EventoPartida {

    private static final double VALOR_PADRAO_ATOMICO = 1.0;

    private final int minuto;
    private final TimeType time;
    private final TipoEvento tipoEvento;
    private final double valor;

    public EventoPartida(int minuto, TimeType time, TipoEvento tipoEvento) {
        this(minuto, time, tipoEvento, VALOR_PADRAO_ATOMICO);
    }
    public EventoPartida(int minuto, TimeType time, TipoEvento tipoEvento, double valor) {
        if (minuto < 0) {
            throw new IllegalArgumentException("O cronometro da partida nao pode registrar minutos negativos.");
        }
        if (time == null) {
            throw new IllegalArgumentException("O escopo de identidade do time nao pode ser nulo.");
        }
        if (tipoEvento == null) {
            throw new IllegalArgumentException("O tipo de evento tatico nao pode ser nulo.");
        }

        this.minuto = minuto;
        this.time = time;
        this.tipoEvento = tipoEvento;
        this.valor = valor;
    }

    public int getMinuto() {
        return this.minuto;
    }
    public TimeType getTime() {
        return this.time;
    }

    public TipoEvento getTipoEvento() {
        return this.tipoEvento;
    }
    public double getValor() {
        return this.valor;
    }

    @Override
    public String toString() {
        return "EventoPartida{" +
                "minuto=" + minuto +
                ", time=" + time +
                ", tipoEvento=" + tipoEvento +
                ", valor=" + valor +
                '}';
    }
}
