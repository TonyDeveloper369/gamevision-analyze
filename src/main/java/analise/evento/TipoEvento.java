package analise.evento;

import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum TipoEvento {

    GOL(CategoriaEvento.CRITICO, 5.0, 1.0, true),
    PENALTI(CategoriaEvento.CRITICO, 4.2, 0.95, true),
    CHUTE_NO_GOL(CategoriaEvento.OFENSIVO, 2.8, 0.72, false),
    ATAQUE_PERIGOSO(CategoriaEvento.OFENSIVO, 2.0, 0.58, false),
    ESCANTEIO(CategoriaEvento.OFENSIVO, 1.4, 0.45, false),
    DEFESA_GOLEIRO(CategoriaEvento.DEFENSIVO, 1.6, 0.30, false),
    FALTA(CategoriaEvento.DEFENSIVO, 0.8, 0.15, false),
    CARTAO_AMARELO(CategoriaEvento.CRITICO, 1.2, 0.35, false),
    CARTAO_VERMELHO(CategoriaEvento.CRITICO, 4.8, 0.98, true),
    POSSE_BOLA(CategoriaEvento.CONTEXTUAL, 0.5, 0.10, false),
    SUBSTITUICAO(CategoriaEvento.CONTEXTUAL, 0.3, 0.05, false),
    IMPEDIMENTO(CategoriaEvento.CONTEXTUAL, 0.4, 0.08, false);

    private final CategoriaEvento categoria;
    private final double pesoImpacto;
    private final double criticidade;
    private final boolean rupturaContextual;

    private static final Map<String, TipoEvento> LOOKUP_CACHE = Stream.of(values())
            .collect(Collectors.toUnmodifiableMap(TipoEvento::name, Function.identity()));

    TipoEvento(final CategoriaEvento categoria, final double pesoImpacto,
               final double criticidade, final boolean rupturaContextual) {
        this.categoria = categoria;
        this.pesoImpacto = pesoImpacto;
        this.criticidade = criticidade;
        this.rupturaContextual = rupturaContextual;
    }

    public CategoriaEvento getCategoria() {
        return this.categoria;
    }

    public double getPesoImpacto() {
        return this.pesoImpacto;
    }
    public double getCriticidade() {
        return this.criticidade;
    }
    public boolean isRupturaContextual() {
        return this.rupturaContextual;
    }
    public static Optional<TipoEvento> buscarPorNome(String nome) {
        if (nome == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(LOOKUP_CACHE.get(nome.toUpperCase().trim()));
    }
}
