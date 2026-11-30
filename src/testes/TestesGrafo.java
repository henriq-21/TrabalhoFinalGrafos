
package testes;

import modelo.Grafo;

import java.util.List;

public class TestesGrafo {

    private static int testesExecutados = 0;
    private static int testesAprovados = 0;

    private static void verificar(boolean condicao, String descricao) {
        testesExecutados++;

        if (condicao) {
            testesAprovados++;
            System.out.println("[OK] " + descricao);
        } else {
            System.out.println("[FALHA] " + descricao);
        }
    }

    public static void main(String[] args) {

        Grafo grafo = new Grafo(4);

        System.out.println("===== TESTE DE ADIÇÃO DE ARESTAS =====");

        grafo.adicionarAresta(0, 1);
        grafo.adicionarAresta(0, 2);
        grafo.adicionarAresta(1, 3);
        grafo.adicionarAresta(1, 2);
        grafo.adicionarAresta(2, 3);

        verificar(grafo.getQuantidadeArestas() == 5,
                "Adicionar cinco arestas.");

        System.out.println("\n===== TESTE DE OPERAÇÕES INVÁLIDAS =====");

        grafo.adicionarAresta(2, 2);   // Laço
        grafo.adicionarAresta(1, 2);   // Duplicidade
        grafo.adicionarAresta(2, 5);   // Vértice inválido
        grafo.adicionarAresta(-1, -1); // Vértices inválidos

        verificar(grafo.getQuantidadeArestas() == 5,
                "Operações inválidas não alteram a quantidade de arestas.");

        verificar(!grafo.getVizinhos(2).contains(2),
                "Não adicionar laços.");

        verificar(
                grafo.getVizinhos(1).stream()
                        .filter(v -> v == 2)
                        .count() == 1,
                "Não adicionar arestas duplicadas.");

        System.out.println("\n===== TESTE DE EXISTÊNCIA DE ARESTAS =====");

        verificar(grafo.temAresta(0, 1),
                "Verificar existência de aresta (0, 1).");

        verificar(grafo.temAresta(1, 0),
                "Verificar existência de aresta no sentido inverso (1, 0).");

        verificar(!grafo.temAresta(0, 3),
                "Verificar ausência de aresta entre (0, 3).");

        verificar(!grafo.temAresta(2, 5),
                "Retornar false para vértices inválidos.");

        System.out.println("\n===== TESTE DE VIZINHANÇA =====");

        verificar(grafo.getVizinhos(0).equals(List.of(1, 2)),
                "Vizinhos do vértice 0.");

        verificar(grafo.getVizinhos(1).equals(List.of(0, 3, 2)),
                "Vizinhos do vértice 1.");

        verificar(grafo.getVizinhos(2).equals(List.of(0, 1, 3)),
                "Vizinhos do vértice 2.");

        verificar(grafo.getVizinhos(3).equals(List.of(1, 2)),
                "Vizinhos do vértice 3.");

        System.out.println("\n===== TESTE DE GRAUS =====");

        verificar(grafo.getGrau(0) == 2, "Grau do vértice 0.");
        verificar(grafo.getGrau(1) == 3, "Grau do vértice 1.");
        verificar(grafo.getGrau(2) == 3, "Grau do vértice 2.");
        verificar(grafo.getGrau(3) == 2, "Grau do vértice 3.");

        System.out.println("\n===== TESTE DE INTEGRIDADE =====");

        boolean simetrico = true;

        for (int v = 0; v < grafo.getQuantidadeVertices(); v++) {
            for (int vizinho : grafo.getVizinhos(v)) {
                if (!grafo.getVizinhos(vizinho).contains(v)) {
                    simetrico = false;
                }
            }
        }

        verificar(simetrico, "Simetria das listas de adjacência.");

        verificar(grafo.getQuantidadeVertices() == 4,
                "Quantidade total de vértices.");

        System.out.println("\n===== TESTE DE PROTEÇÃO =====");

        boolean listaProtegida = false;

        try {
            grafo.getVizinhos(0).add(3);
        } catch (UnsupportedOperationException erro) {
            listaProtegida = true;
        }

        verificar(listaProtegida,
                "Impedir modificações externas na lista de vizinhos.");

        boolean verticeInvalido = false;

        try {
            grafo.getVizinhos(5);
        } catch (IllegalArgumentException erro) {
            verticeInvalido = true;
        }

        verificar(verticeInvalido,
                "Lançar exceção ao consultar vértice inválido.");

        System.out.println("\n===== REPRESENTAÇÃO DO GRAFO =====");

        grafo.imprimirGrafo();

        System.out.println("\nTotal de vértices: "
                + grafo.getQuantidadeVertices());

        System.out.println("Total de arestas: "
                + grafo.getQuantidadeArestas());

        System.out.println("\n===== RESULTADO DOS TESTES =====");

        System.out.println("Testes executados: " + testesExecutados);
        System.out.println("Testes aprovados: " + testesAprovados);
        System.out.println("Testes reprovados: "
                + (testesExecutados - testesAprovados));
    }
}
