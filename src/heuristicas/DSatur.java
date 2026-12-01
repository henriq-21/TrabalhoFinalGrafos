package heuristicas;

import modelo.Grafo;

import java.util.*;

public class DSatur implements HeuristicaColoracao{

    @Override
    public int[] colorir (Grafo graph)
    {
        // Verifica se o grafo dado existe ou não
        if (graph == null)
            throw new IllegalArgumentException("O grafo não pode ser nulo.");

        // Variáveis para coloração
        int qntd_vertex = graph.getQuantidadeVertices();
        int[] cores = new int[qntd_vertex];
        Arrays.fill(cores, -1);

        if (qntd_vertex == 0)
        {
            return cores;
        }
        // Separa os graus dos vértices ainda nn coloridos PARA DESEMPATE!
        int[] grauNaoColorido = new int[qntd_vertex];

        // Pegar qntd de cores distintas pelos vizinhos de cada vértice
        List<Set<Integer>> coresVizinhas = new ArrayList<>(qntd_vertex);


        for (int i = 0; i < qntd_vertex; i++)
        {
            grauNaoColorido[i] = graph.getGrau(i);
            coresVizinhas.add(new HashSet<>());
        }

        // Colorir um vértice por interação
        for (int passo = 0; passo < qntd_vertex; passo++)
        {
            int escolhido = nextVertex(cores, coresVizinhas, grauNaoColorido);

            int cor = encontrarMenorCor(coresVizinhas.get(escolhido));
            cores[escolhido] = cor;

            for (int vizinho : graph.getVizinhos(escolhido))
            {
                if (cores[vizinho] == -1)
                {
                    coresVizinhas.get(vizinho).add(cor);
                    grauNaoColorido[vizinho]--;
                }
            }
        }
        // Retorna o array que contém as cores de todos os vértices
        return cores;
    }

    // Devolve para a classe quem é o próximo vértice a ser colorido
    private int nextVertex(int[] cores, List<Set<Integer>> coresVizinhas, int[] grauNaoColorido)
    {
        // Variáveis
        int escolhido = -1;
        int maiorSat = -1;
        int maiorGrau = -1;

        for (int v = 0; v < cores.length; v++)
        {
            if (cores[v] != -1){
                continue;
            }

            int sat = coresVizinhas.get(v).size();

            if (sat >maiorSat || (sat == maiorSat && grauNaoColorido[v] > maiorGrau))
            {
                maiorSat = sat;
                maiorGrau = grauNaoColorido[v];
                escolhido = v;
            }
        }
        return escolhido;
    }

    // retorna para a classe qual é a menor cor que pode colorir o vértice
    private int encontrarMenorCor(Set<Integer> coresUsadas){

        int cor = 0;
        while (coresUsadas.contains(cor))
        {
            cor++;
        }
        return cor;
    }
}
