package testes;

import java.util.Random;
import modelo.Grafo;
import geracao.GeradorGrafos;

public class TestesGeradorGrafos {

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

        int n = 30;
        double densidade = 0.35;
        Random random = new Random(42);

        System.out.println("===== TESTE DE GERAÇÃO =====");

        Grafo grafo = GeradorGrafos.gerarErdosRenyi(
                n, densidade, random
        );

        verificar(grafo != null,
                "Grafo gerado corretamente.");

        verificar(grafo.getQuantidadeVertices() == n,
                "Quantidade correta de vértices.");

        verificar(grafo.getQuantidadeArestas() > 0,
                "Grafo possui pelo menos uma aresta.");

        int maxArestas = n * (n - 1) / 2;

        verificar(grafo.getQuantidadeArestas() < maxArestas,
                "Grafo não é completo.");

        System.out.println("\n===== TESTE DE INTEGRIDADE =====");

        boolean semLacos = true;
        boolean semDuplicidades = true;
        boolean simetrico = true;

        for (int v = 0; v < n; v++) {

            for (int vizinho : grafo.getVizinhos(v)) {

                if (v == vizinho) {
                    semLacos = false;
                }

                if (!grafo.getVizinhos(vizinho).contains(v)) {
                    simetrico = false;
                }
            }

            long quantidadeVizinhosDistintos =
                    grafo.getVizinhos(v).stream().distinct().count();

            if (quantidadeVizinhosDistintos !=
                    grafo.getVizinhos(v).size()) {
                semDuplicidades = false;
            }
        }

        verificar(semLacos, "Grafo não possui laços.");
        verificar(semDuplicidades, "Grafo não possui arestas duplicadas.");
        verificar(simetrico, "Grafo não direcionado (simetria).");

        System.out.println("\n===== TESTE DE QUANTIDADE DE ARESTAS =====");

        int somaGraus = 0;

        for (int v = 0; v < n; v++) {
            somaGraus += grafo.getGrau(v);
        }

        verificar(somaGraus == 2 * grafo.getQuantidadeArestas(),
                "Soma dos graus corresponde ao dobro da quantidade de arestas.");

        System.out.println("\n===== TESTE DE REPRODUTIBILIDADE =====");

        Grafo grafo2 = GeradorGrafos.gerarErdosRenyi(
                n, densidade, new Random(42)
        );

        boolean mesmosVizinhos = true;

        for (int v = 0; v < n; v++) {
            if (!grafo.getVizinhos(v).equals(grafo2.getVizinhos(v))) {
                mesmosVizinhos = false;
                break;
            }
        }

        verificar(mesmosVizinhos,
                "Mesma semente produz o mesmo grafo.");

        System.out.println("\n===== TESTE DE DENSIDADE =====");

        Grafo grafoDenso = GeradorGrafos.gerarErdosRenyi(
                100, 0.8, new Random(42)
        );

        Grafo grafoEsparso = GeradorGrafos.gerarErdosRenyi(
                100, 0.2, new Random(42)
        );

        verificar(
                grafoDenso.getQuantidadeArestas()
                        > grafoEsparso.getQuantidadeArestas(),
                "Maior densidade produz mais arestas."
        );

        System.out.println("\n===== TESTE DE PARÂMETROS INVÁLIDOS =====");

        boolean nInvalido = false;
        boolean densidadeZero = false;
        boolean densidadeUm = false;
        boolean densidadeNegativa = false;

        try {
            GeradorGrafos.gerarErdosRenyi(2, 0.5, new Random());
        } catch (IllegalArgumentException erro) {
            nInvalido = true;
        }

        try {
            GeradorGrafos.gerarErdosRenyi(10, 0.0, new Random());
        } catch (IllegalArgumentException erro) {
            densidadeZero = true;
        }

        try {
            GeradorGrafos.gerarErdosRenyi(10, 1.0, new Random());
        } catch (IllegalArgumentException erro) {
            densidadeUm = true;
        }

        try {
            GeradorGrafos.gerarErdosRenyi(10, -0.5, new Random());
        } catch (IllegalArgumentException erro) {
            densidadeNegativa = true;
        }

        verificar(nInvalido, "Rejeitar n menor que 3.");
        verificar(densidadeZero, "Rejeitar densidade igual a zero.");
        verificar(densidadeUm, "Rejeitar densidade igual a um.");
        verificar(densidadeNegativa, "Rejeitar densidade negativa.");

        System.out.println("\n===== RESULTADO FINAL =====");

        System.out.println("Vértices: " + grafo.getQuantidadeVertices());
        System.out.println("Arestas: " + grafo.getQuantidadeArestas());
        System.out.println("Densidade solicitada: " + densidade);

        System.out.println("\nTestes executados: " + testesExecutados);
        System.out.println("Testes aprovados: " + testesAprovados);
        System.out.println("Testes reprovados: "
                + (testesExecutados - testesAprovados));

        grafo.imprimirGrafo();
    }
}

