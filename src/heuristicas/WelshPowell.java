package heuristicas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import modelo.Grafo;

public class WelshPowell implements HeuristicaColoracao {

    @Override
    public int[] colorir(Grafo grafo) {
        if (grafo == null) {
            throw new IllegalArgumentException("O grafo não pode ser nulo.");
        }

        int quantidadeVertices = grafo.getQuantidadeVertices();
        int[] cores = new int[quantidadeVertices];
        Arrays.fill(cores, -1);

        if (quantidadeVertices == 0) {
            return cores;
        }

        List<Integer> verticesOrdenados = new ArrayList<>(quantidadeVertices);
        for (int i = 0; i < quantidadeVertices; i++) {
            verticesOrdenados.add(i);
        }

        verticesOrdenados.sort((v1, v2) -> {
            int comparacaoGrau = Integer.compare(grafo.getGrau(v2), grafo.getGrau(v1));
            if (comparacaoGrau != 0) {
                return comparacaoGrau;
            }
            return Integer.compare(v1, v2);
        });

        boolean[] coresIndisponiveis = new boolean[quantidadeVertices];

        for (int vertice : verticesOrdenados) {
            Arrays.fill(coresIndisponiveis, false);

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
