package analise.state;

import analise.evento.EventoTemporal;

public class ChutesNoGol
        extends EstatisticaTemporal {

    public ChutesNoGol() {
        super(0.12);
    }

    public void registrar(
            EventoTemporal evento
    ) {

        adicionarEvento(evento);
    }
}
