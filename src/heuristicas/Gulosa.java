package heuristicas;

import java.util.Arrays;
import modelo.Grafo;

public class Gulosa implements HeuristicaColoracao {

    @Override
    public int[] colorir(Grafo grafo) {
        int quantidadeVertices = grafo.getQuantidadeVertices();

        int[] cores = new int[quantidadeVertices];

        Arrays.fill(cores, -1);

        for (int vertice = 0;
             vertice < quantidadeVertices;
             vertice++) {

            boolean[] coresIndisponiveis = new boolean[quantidadeVertices];

            for (int vizinho : grafo.getVizinhos(vertice)) {
                if (cores[vizinho] != -1) {
                    coresIndisponiveis[cores[vizinho]] = true;

                }
            }

            int cor = 0;

            while (coresIndisponiveis[cor]) {
                cor++;
            }

            cores[vertice] = cor;
        }
        return cores;
    }
}