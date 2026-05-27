package analise.state;

import analise.evento.GolEvento;

import java.util.ArrayList;
import java.util.List;

public class Placar {

    private int golsMandante;

    private int golsVisitante;

    private final List<GolEvento> historicoGols;

    public Placar() {

        this.golsMandante = 0;

        this.golsVisitante = 0;

        this.historicoGols =
                new ArrayList<>();
    }

    public void registrarGol(
            GolEvento evento
    ) {

        validarEvento(evento);

        historicoGols.add(evento);

        if (evento.time() == TimeType.MANDANTE) {

            golsMandante++;

        } else {

            golsVisitante++;
        }
    }

    private void validarEvento(
            GolEvento evento
    ) {

        if (evento.minuto() < 0) {

            throw new IllegalArgumentException(
                    "Minuto invalido."
            );
        }
    }

    public int getGolsMandante() {
        return golsMandante;
    }

    public int getGolsVisitante() {
        return golsVisitante;
    }

    public int getSaldoMandante() {
        return golsMandante - golsVisitante;
    }

    public int getSaldoVisitante() {
        return golsVisitante - golsMandante;
    }

    public boolean isEmpate() {
        return golsMandante == golsVisitante;
    }

    public boolean mandanteVence() {
        return golsMandante > golsVisitante;
    }

    public boolean visitanteVence() {
        return golsVisitante > golsMandante;
    }

    public List<GolEvento> getHistoricoGols() {

        return List.copyOf(historicoGols);
    }
}