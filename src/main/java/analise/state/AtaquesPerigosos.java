package analise.state;

import analise.evento.EventoTemporal;

public class AtaquesPerigosos
        extends EstatisticaTemporal {

    public AtaquesPerigosos() {
        super(0.15);
    }

    public void registrar(
            EventoTemporal evento
    ) {

        adicionarEvento(evento);
    }
}