package analise.state;

public enum TimeType {

    MANDANTE,
    VISITANTE;

    public TimeType getOposto() {
        return this == MANDANTE ? VISITANTE : MANDANTE;
    }
}
