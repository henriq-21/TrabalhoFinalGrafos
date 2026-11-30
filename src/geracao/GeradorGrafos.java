package geracao;

import java.util.Random;
import modelo.Grafo;

public class GeradorGrafos {

    public static Grafo gerarErdosRenyi(int n, double densidade, Random random) {
        if (n < 3) {
            throw new IllegalArgumentException("Use n >= 3 para gerar grafos não-completos com arestas.");
        }
        if (densidade <= 0.0 || densidade >= 1.0) {
            throw new IllegalArgumentException("A densidade deve estar estritamente entre 0.0 e 1.0.");
        }

        Grafo grafo = new Grafo(n);
        long maxArestas = (long) n * (n - 1) / 2;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (random.nextDouble() < densidade) {
                    grafo.adicionarAresta(i, j);
                }
            }
        }

        // Caso raro (n pequeno e densidade muito baixa): garante ao menos 1 aresta
        if (grafo.getQuantidadeArestas() == 0) {
            grafo.adicionarAresta(0, 1);
        }

        // Caso raro (n pequeno e densidade muito alta): evita grafo completo
        //TODO: Revisar depois para não usar recursão
        if (grafo.getQuantidadeArestas() == maxArestas) {
            return gerarErdosRenyi(n, densidade, random);
        }

        return grafo;
    }
}