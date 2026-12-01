package testes;

import heuristicas.DSatur;
import heuristicas.HeuristicaColoracao;
import modelo.Grafo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class TesteDSATUR {

    private HeuristicaColoracao dsatur;

    @BeforeEach
    public void setUp() {
        dsatur = new DSatur();
    }

    // --- Casos de borda ---

    @Test
    public void excecaoGrafoNulo() {
        assertThrows(IllegalArgumentException.class, () -> dsatur.colorir(null));
    }

    @Test
    public void grafoSemVertex() {
        Grafo grafo = new Grafo(0);
        int[] cores = dsatur.colorir(grafo);

        assertNotNull(cores);
        assertEquals(0, cores.length);
    }

    @Test
    public void grafoUmVertice() {
        Grafo grafo = new Grafo(1);
        int[] cores = dsatur.colorir(grafo);

        validarColoracao(grafo, cores);
        assertArrayEquals(new int[]{0}, cores);
    }

    @Test
    public void colorirSemAresta() {
        Grafo grafo = new Grafo(5);
        int[] cores = dsatur.colorir(grafo);

        validarColoracao(grafo, cores);
        assertEquals(1, contarCoresDistintas(cores));
        assertArrayEquals(new int[]{0, 0, 0, 0, 0}, cores);
    }

    // --- Grafos com número cromático conhecido ---

    @Test
    public void grafoCompletoK4() {
        Grafo grafo = new Grafo(4);
        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                grafo.adicionarAresta(i, j);
            }
        }

        int[] cores = dsatur.colorir(grafo);

        validarColoracao(grafo, cores);
        assertEquals(4, contarCoresDistintas(cores));
    }

    @Test
    public void cicloImparC5() {
        Grafo grafo = new Grafo(5);
        grafo.adicionarAresta(0, 1);
        grafo.adicionarAresta(1, 2);
        grafo.adicionarAresta(2, 3);
        grafo.adicionarAresta(3, 4);
        grafo.adicionarAresta(4, 0);

        int[] cores = dsatur.colorir(grafo);

        validarColoracao(grafo, cores);
        assertEquals(3, contarCoresDistintas(cores));
    }

    @Test
    public void grafoBipartidoK33() {
        // DSATUR sempre encontra a coloração ótima (2 cores) em grafos bipartidos
        Grafo grafo = new Grafo(6);
        for (int i = 0; i < 3; i++) {
            for (int j = 3; j < 6; j++) {
                grafo.adicionarAresta(i, j);
            }
        }

        int[] cores = dsatur.colorir(grafo);

        validarColoracao(grafo, cores);
        assertEquals(2, contarCoresDistintas(cores));
    }

    @Test
    public void grafoDesconexo() {
        Grafo grafo = new Grafo(6);
        // Componente 1: triângulo K3 (exige 3 cores)
        grafo.adicionarAresta(0, 1);
        grafo.adicionarAresta(1, 2);
        grafo.adicionarAresta(2, 0);
        // Componente 2: aresta K2 (exige 2 cores)
        grafo.adicionarAresta(3, 4);
        // Componente 3: vértice 5 isolado (exige 1 cor)

        int[] cores = dsatur.colorir(grafo);

        validarColoracao(grafo, cores);
        assertEquals(3, contarCoresDistintas(cores));
    }

    // --- Validação da saturação dinâmica (Lógica) ---

    @Test
    public void caminhoMalNumeradoSuperaGulosoSimples() {
        // Caminho 0 - 3 - 2 - 1:
        // Um guloso sequencial (0, 1, 2, 3) coloriria com 3 cores ([0, 0, 1, 2]).
        // O DSATUR começa pelo vértice de maior grau e propaga saturação, usando 2 cores.
        Grafo grafo = new Grafo(4);
        grafo.adicionarAresta(0, 3);
        grafo.adicionarAresta(3, 2);
        grafo.adicionarAresta(2, 1);

        int[] cores = dsatur.colorir(grafo);

        validarColoracao(grafo, cores);
        assertEquals(2, contarCoresDistintas(cores));
    }

    // --- Métodos auxiliares ---

    private void validarColoracao(Grafo grafo, int[] cores) {
        assertNotNull(cores, "O vetor de cores não deve ser nulo.");
        assertEquals(
                grafo.getQuantidadeVertices(),
                cores.length,
                "O vetor de cores deve ter o mesmo tamanho da quantidade de vértices."
        );

        for (int v = 0; v < grafo.getQuantidadeVertices(); v++) {
            assertTrue(cores[v] >= 0, "O vértice " + v + " ficou sem cor.");

            for (int vizinho : grafo.getVizinhos(v)) {
                assertNotEquals(
                        cores[v],
                        cores[vizinho],
                        "Conflito de cor entre os vértices adjacentes " + v + " e " + vizinho
                );
            }
        }
    }
    // Quantas cores diferentes
    private long contarCoresDistintas(int[] cores) {
        return Arrays.stream(cores).distinct().count();
    }
}