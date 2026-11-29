package testes;

import modelo.Grafo;

public class Testes {    

    public static void main(String args[]) {
        Grafo grafo = new Grafo(4);
        grafo.adicionarAresta(0, 1);
        grafo.adicionarAresta(0, 2);
        grafo.adicionarAresta(1, 3);
        grafo.adicionarAresta(1, 2);
        grafo.adicionarAresta(2, 3);
        grafo.adicionarAresta(2, 2);   //Laço
        grafo.adicionarAresta(1, 2);   //Aresta duplicada
        grafo.adicionarAresta(2, 5);   //Vértice inválido
        grafo.adicionarAresta(-1, -1); //Vértices inválidos e aresta inválida
        grafo.imprimirGrafo();
        System.out.println("Total de vértices: " + grafo.getQuantidadeVertices());
        System.out.println("Total de arestas: " + grafo.getQuantidadeArestas());
        System.out.println("Vizinhos do vértice 0: " + grafo.getVizinhos(0));
        System.out.println("Grau do vértice 1: " + grafo.getGrau(1));
    }
}
