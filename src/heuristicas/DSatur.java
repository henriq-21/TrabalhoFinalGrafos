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
        }

        // Retorna o array que contém as cores de todos os vértices
        return cores;
    }


    private int nextVertex(int[] cores, List<Set<Integer>> coresVizinhas, int[] grauNaoColorido)
    {
        // TODO
        int escolhido = -1;
        return escolhido;
    }

    private int encontrarMenorCor(){

        return -1;
    }
}
