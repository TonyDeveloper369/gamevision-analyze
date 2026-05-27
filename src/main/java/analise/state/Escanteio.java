package analise.state;

import analise.evento.EventoTemporal;

public class Escanteio
        extends EstatisticaTemporal {

    public Escanteio() {
        super(0.08);
    }

    public void registrar(
            EventoTemporal evento
    ) {

        adicionarEvento(evento);
    }
}
