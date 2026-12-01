package resultados;

public class ResultadoColoracao {

    private final int qtdArestas;
    private final int qtdVertices;
    private final int qtdCores;
    private final double densidade;
    private final long tempoExec;
    private final String heuristicaUsada;

    public ResultadoColoracao(int qtdArestas, int qtdVertices, int qtdCores, double densidade, long tempoExec, String heuristicaUsada) {
        this.qtdArestas = qtdArestas;
        this.qtdVertices = qtdVertices;
        this.qtdCores = qtdCores;
        this.densidade = densidade;
        this.tempoExec = tempoExec;
        this.heuristicaUsada = heuristicaUsada;
    }

    public int getQtdArestas() {
        return qtdArestas;
    }

    public int getQtdVertices() {
        return qtdVertices;
    }

    public int getQtdCores() {
        return qtdCores;
    }

    public double getDensidade() {
        return densidade;
    }

    public long getTempoExecucao() {
        return tempoExec;
    }

    public String getHeuristicaUsada() {
        return heuristicaUsada;
    }

}