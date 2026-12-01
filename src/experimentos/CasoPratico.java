package experimentos;

import heuristicas.DSatur;
import heuristicas.Gulosa;
import heuristicas.HeuristicaColoracao;
import heuristicas.WelshPowell;
import modelo.Grafo;
import resultados.ResultadoColoracao;

public class CasoPratico {

    public void executar() {
        // 1. Nomes das 10 disciplinas (vértices 0 a 9)
        String[] disciplinas = {
            "Algoritmos e Programação",      // 0
            "Cálculo I",                     // 1
            "Estruturas de Dados",           // 2
            "Álgebra Linear",                // 3
            "Arquitetura de Computadores",   // 4
            "Probabilidade e Estatística",   // 5
            "Teoria dos Grafos",             // 6
            "Banco de Dados",                // 7
            "Sistemas Operacionais",         // 8
            "Interação Humano-Computador"    // 9
        };

        // Nomes amigáveis para os turnos (cores 0, 1, 2, ...)
        String[] turnos = {
            "Segunda-feira (Manhã)",
            "Segunda-feira (Tarde)",
            "Terça-feira (Manhã)",
            "Terça-feira (Tarde)",
            "Quarta-feira (Manhã)"
        };

        // 2. Montagem do grafo de conflitos entre disciplinas
        Grafo grafoConflitos = new Grafo(disciplinas.length);

        int[][] conflitos = {
            {0, 2}, {0, 4}, {0, 5}, {0, 8},
            {1, 2}, {1, 3}, {1, 6}, {1, 9},
            {2, 3}, {3, 5}, {3, 7}, {3, 8},
            {4, 6}, {4, 8}, {5, 7}, {5, 9},
            {6, 8}, {7, 9}
        };

        for (int i = 0; i < conflitos.length; i++) {
            grafoConflitos.adicionarAresta(conflitos[i][0], conflitos[i][1]);
        }

        int n = grafoConflitos.getQuantidadeVertices();
        int m = grafoConflitos.getQuantidadeArestas();
        double densidade = (2.0 * m) / (n * (n - 1));

        System.out.println("==========================================================");
        System.out.println("CASO PRÁTICO: ALOCAÇÃO DE HORÁRIOS DE PROVAS");
        System.out.println("Disciplinas (vértices): " + n + " | Conflitos (arestas): " + m);
        System.out.println("==========================================================");

        // 3. Executa as 3 heurísticas sobre o mesmo grafo de conflitos
        ExecutorExperimentos executor = new ExecutorExperimentos();
        String[] nomesHeuristicas = {"Gulosa", "Welsh-Powell", "DSATUR"};
        HeuristicaColoracao[] heuristicas = {new Gulosa(), new WelshPowell(), new DSatur()};

        for (int i = 0; i < heuristicas.length; i++) {
            ResultadoColoracao res = executor.executarColoracao(
                    grafoConflitos, heuristicas[i], nomesHeuristicas[i], densidade);

            double tempoMs = res.getTempoExecucao() / 1_000_000.0;
            System.out.println(res.getHeuristicaUsada()
                    + " -> Turnos necessários: " + res.getQtdCores()
                    + " | Tempo: " + tempoMs + " ms");
        }

        // 4. Exibe a grade final recomendada usando o DSATUR
        System.out.println("\n--- Grade de Provas Sugerida (DSATUR) ---");
        DSatur dsatur = new DSatur();
        int[] coresAtribuidas = dsatur.colorir(grafoConflitos);

        for (int v = 0; v < n; v++) {
            int cor = coresAtribuidas[v];
            String nomeTurno = (cor < turnos.length) ? turnos[cor] : "Turno Extra " + cor;
            System.out.println(nomeTurno + " -> " + disciplinas[v]);
        }
        System.out.println("==========================================================");
    }
}
