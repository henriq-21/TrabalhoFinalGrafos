package resultados;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AnalisadorResultados {

    public List<ResultadoInstancias> calcularMedias(List<ResultadoColoracao> resultados) {
        List<ResultadoInstancias> listaMedias = new ArrayList<>();

        // 1. Descobre quais dimensões, densidades e heurísticas existem na lista
        List<Integer> dimensoes = new ArrayList<>();
        List<Double> densidades = new ArrayList<>();
        List<String> heuristicas = new ArrayList<>();

        for (ResultadoColoracao r : resultados) {
            if (!dimensoes.contains(r.getQtdVertices())) {
                dimensoes.add(r.getQtdVertices());
            }
            if (!densidades.contains(r.getDensidade())) {
                densidades.add(r.getDensidade());
            }
            if (!heuristicas.contains(r.getHeuristicaUsada())) {
                heuristicas.add(r.getHeuristicaUsada());
            }
        }

        // 2. Para cada combinação (dimensão, densidade, heurística), calcula a média das 10 instâncias
        for (int dimensao : dimensoes) {
            for (double densidade : densidades) {
                for (String nomeHeuristica : heuristicas) {

                    long somaTempoNs = 0;
                    int somaCores = 0;
                    int somaArestas = 0;
                    int quantidade = 0;

                    for (ResultadoColoracao r : resultados) {
                        boolean mesmaDimensao = (r.getQtdVertices() == dimensao);
                        boolean mesmaDensidade = (r.getDensidade() == densidade);
                        boolean mesmaHeuristica = r.getHeuristicaUsada().equals(nomeHeuristica);

                        if (mesmaDimensao && mesmaDensidade && mesmaHeuristica) {
                            somaTempoNs += r.getTempoExecucao();
                            somaCores += r.getQtdCores();
                            somaArestas += r.getQtdArestas();
                            quantidade++;
                        }
                    }

                    if (quantidade > 0) {
                        // Converte de nanossegundos para milissegundos (ms) ao tirar a média
                        double mediaTempoExec = (somaTempoNs / (double) quantidade) / 1_000_000.0;
                        double mediaCores = somaCores / (double) quantidade;
                        double mediaArestas = somaArestas / (double) quantidade;

                        ResultadoInstancias media = new ResultadoInstancias(
                                nomeHeuristica,
                                dimensao,
                                densidade,
                                mediaTempoExec,
                                mediaCores,
                                mediaArestas
                        );
                        listaMedias.add(media);
                    }
                }
            }
        }
        
        return listaMedias;
    }

    public void exportarParaCsv(List<ResultadoInstancias> medias, String caminhoArquivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(caminhoArquivo))) {
            // Cabeçalho da tabela
            writer.println("heuristica,dimensao,densidade,tempo_medio_ms,media_cores,media_arestas");

            // Linhas de dados (Locale.US garante ponto decimal em vez de vírgula)
            for (ResultadoInstancias item : medias) {
                String linha = String.format(
                        Locale.US,
                        "%s,%d,%.2f,%.6f,%.2f,%.2f",
                        item.getNomeHeuristica(),
                        item.getDimensao(),
                        item.getDensidade(),
                        item.getMediaTempoExec(),
                        item.getMediaCores(),
                        item.getMediaArestas()
                );
                writer.println(linha);
            }

            System.out.println("Arquivo CSV gerado com sucesso em: " + caminhoArquivo);

        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo CSV: " + e.getMessage());
        }
    }
}