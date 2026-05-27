package analise.state;

import analise.evento.EventoTemporal;
import analise.evento.TipoEvento;

import java.util.List;

public class EstatisticasTime {

    private final Escanteio escanteios;

    private final ChutesNoGol chutesNoGol;

    private final AtaquesPerigosos ataquesPerigosos;

    private final PosseBola posseBola;

    public EstatisticasTime() {

        this.escanteios =
                new Escanteio();

        this.chutesNoGol =
                new ChutesNoGol();

        this.ataquesPerigosos =
                new AtaquesPerigosos();

        this.posseBola =
                new PosseBola();
    }

    public void processarEvento(
            EventoTemporal evento
    ) {

        TipoEvento tipo =
                evento.tipoEvento();

        switch (tipo) {

            case ESCANTEIO ->
                    escanteios
                            .registrar(evento);

            case CHUTE_NO_GOL ->
                    chutesNoGol
                            .registrar(evento);

            case ATAQUE_PERIGOSO ->
                    ataquesPerigosos
                            .registrar(evento);

            case POSSE_BOLA ->
                    posseBola
                            .atualizar(evento);

            default -> {
            }
        }
    }

    public List<EventoTemporal>
    getEventosEscanteios() {

        return escanteios.getEventos();
    }

    public List<EventoTemporal>
    getEventosChutesNoGol() {

        return chutesNoGol.getEventos();
    }

    public List<EventoTemporal>
    getEventosAtaquesPerigosos() {

        return ataquesPerigosos.getEventos();
    }

    public PosseBola getPosseBola() {
        return posseBola;
    }
}