package resultados;

public class ResultadoInstancias {

    private final String nomeHeuristica;
    private final int dimensao;
    private final double densidade;
    private final double mediaTempoExec;
    private final double mediaCores;
    private final double mediaArestas;

    public ResultadoInstancias(String nomeHeuristica, int dimensao, double densidade, double mediaTempoExec, double mediaCores, double mediaArestas) {
        this.nomeHeuristica = nomeHeuristica;
        this.dimensao = dimensao;
        this.densidade = densidade;
        this.mediaTempoExec = mediaTempoExec;
        this.mediaCores = mediaCores;
        this.mediaArestas = mediaArestas;    
    }

    public String getNomeHeuristica() {
        return nomeHeuristica;
    }

    public int getDimensao() {
        return dimensao;
    }

    public double getDensidade() {
        return densidade;
    }

    public double getMediaTempoExec() {
        return mediaTempoExec;
    }

    public double getMediaCores() {
        return mediaCores;
    }

    public double getMediaArestas() {
        return mediaArestas;
    }

}