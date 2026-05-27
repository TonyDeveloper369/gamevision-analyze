package analise.orchestrator;

import analise.evento.EventoPartida;
import analise.evento.EventoTemporal;
import analise.state.AnalisadorPartida;

public class AnaliseOrchestrator {

    private final AnalisadorPartida analisador;

    public AnaliseOrchestrator() {
        this.analisador = new AnalisadorPartida();
    }

    public void processarEvento(EventoTemporal evento) {
        if (evento == null) return;
        analisador.processarEvento(evento);
    }

    public AnalisadorPartida getAnalisador() {
        return analisador;
    }
}