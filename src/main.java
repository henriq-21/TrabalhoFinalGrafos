import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import experimentos.CasoPratico;
import experimentos.ExecutorExperimentos;
import geracao.GeradorGrafos;
import heuristicas.HeuristicaColoracao;
import heuristicas.Gulosa;
import heuristicas.WelshPowell;
import modelo.Grafo;
import heuristicas.DSatur;
import resultados.AnalisadorResultados;
import resultados.ResultadoColoracao;
import resultados.ResultadoInstancias;

public class Main {

    public static void main(String args []) {
        //Caso prático
        CasoPratico casoPratico = new CasoPratico();
        casoPratico.executar();

        //Cria 240 instâncias de grafos aleatórios
        //Parâmetros adotados:
        //dimensoes = {10, 100, 500, 1000, 2000, 3000, 4000, 5000}
        //densidades = {0.3, 0.5, 0.8}
        //heuristicas = {"Gulosa", "Welsh-Powell", "DSATUR"}

        ExecutorExperimentos executor = new ExecutorExperimentos();
        Random random = new Random(42);
        List<ResultadoColoracao> resultados = new ArrayList<>();

        String[] nomesHeuristicas = {"Gulosa", "Welsh-Powell", "DSATUR"};
        HeuristicaColoracao[] heuristicas = {new Gulosa(), new WelshPowell(), new DSatur()};
        int[] dimensoes = {10, 100, 500, 1000, 2000, 3000, 4000, 5000};
        double[] densidades = {0.3, 0.5, 0.8};

        for (int dimensao: dimensoes) {          //Dimensão
            for (double densidade: densidades) { //Densidade

                Grafo grafoAleatorio = null;
                for (int i = 0; i < 10; i++) {   //Instância                    
                    grafoAleatorio = GeradorGrafos.gerarErdosRenyi(dimensao, densidade, random);

                    for (int j = 0; j < heuristicas.length; j++) { //Heurística
                        ResultadoColoracao resultColora = executor.executarColoracao(grafoAleatorio, heuristicas[j], nomesHeuristicas[j], densidade);
                        resultados.add(resultColora);
                    }

                    grafoAleatorio = null;
                }
            }
            System.out.println("Terminou uma dimensão e densidade!");
        }

        AnalisadorResultados analisador = new AnalisadorResultados();
        List<ResultadoInstancias> mediasFinais = analisador.calcularMedias(resultados);

        analisador.exportarParaCsv(mediasFinais, "resultados_experimentos.csv");

        System.out.println("--------------------------------------------------");

    }
}


