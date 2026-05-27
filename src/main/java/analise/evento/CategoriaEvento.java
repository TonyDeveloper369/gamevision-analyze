package analise.evento;

public enum CategoriaEvento {

    OFENSIVO,

    DEFENSIVO,

    CRITICO,

    CONTEXTUAL;

    public boolean afetaIntensidadeOfensiva() {
        return this == OFENSIVO || this == CRITICO;
    }
}
