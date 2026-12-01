package experimentos;

import heuristicas.HeuristicaColoracao;
import modelo.Grafo;
import resultados.ResultadoColoracao;

public class ExecutorExperimentos {

    private int calcularCores(int[] grafoColorido) {
        int maior = - 1;
        int n = grafoColorido.length;

        for (int i = 0; i < n; i++) {
            if (grafoColorido[i] > maior) {
                maior = grafoColorido[i];
            }
        }

        return maior + 1;
    }

    public ResultadoColoracao executarColoracao(Grafo grafo, HeuristicaColoracao heuristica, String nomeHeuristica, double densidade){
        long inicio = System.nanoTime();
        int[] grafoColorido = heuristica.colorir(grafo);
        long fim = System.nanoTime();
        
        int totalCores = calcularCores(grafoColorido);
        long tempoExec = fim - inicio;

        return new ResultadoColoracao(grafo.getQuantidadeArestas(), grafo.getQuantidadeVertices(), totalCores, densidade, tempoExec, nomeHeuristica);
    }

}