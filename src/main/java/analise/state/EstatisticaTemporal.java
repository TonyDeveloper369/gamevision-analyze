package analise.state;

import analise.evento.EventoTemporal;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.stream.Collectors;

public abstract class EstatisticaTemporal {

    protected final Deque<EventoTemporal> eventos;
    protected final double decayLambda; // coeficiente de decaimento temporal

    protected EstatisticaTemporal(double decayLambda) {
        this.eventos = new ArrayDeque<>();
        this.decayLambda = decayLambda;
    }

    protected void adicionarEvento(EventoTemporal evento) {
        if (evento == null) throw new IllegalArgumentException("Evento nao pode ser null");
        if (evento.minuto() < 0) throw new IllegalArgumentException("Minuto nao pode ser negativo");
        eventos.addLast(evento);
    }

    public List<Integer> getMinutosRegistrados() {
        return eventos.stream().map(EventoTemporal::minuto).collect(Collectors.toList());
    }
    protected double calcularValorIncremental(int currentTime) {
        double soma = 0.0;
        for (EventoTemporal e : eventos) {
            double delta = currentTime - e.minuto();
            double peso = Math.exp(-decayLambda * delta);
            soma += e.intensidade() * peso;
        }
        return Math.min(Math.max(soma, 0.0), 1.0); // normaliza entre 0 e 1
    }

    protected void limparEventosAntigos(int limiteMinuto) {
        while (!eventos.isEmpty() && eventos.peekFirst().minuto() < limiteMinuto) {
            eventos.removeFirst();
        }
    }

    public int getQuantidadeTotalEventos() {
        return eventos.size();
    }
    public List<EventoTemporal> getEventos() {
        return List.copyOf(eventos);
    }
}