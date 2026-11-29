package testes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import heuristicas.WelshPowell;
import modelo.Grafo;

public class TesteWelshPowell {

    @Test
    public void deveLancarExcecaoParaGrafoNulo() {
        WelshPowell wp = new WelshPowell();
        assertThrows(IllegalArgumentException.class, () -> wp.colorir(null));
    }

    @Test
    public void deveTratarGrafoSemVertices() {
        Grafo g = new Grafo(0);
        WelshPowell wp = new WelshPowell();

        int[] cores = wp.colorir(g);

        assertEquals(0, cores.length);
        assertTrue(Validador.coloracaoValida(g, cores));
        assertTrue(coresConsecutivasSemLacunas(cores));
    }

    @Test
    public void deveColorirGrafoSemArestasComUmaCor() {
        Grafo g = new Grafo(5);
        WelshPowell wp = new WelshPowell();

        int[] cores = wp.colorir(g);

        assertEquals(1, quantidadeCoresDistintas(cores));
        for (int cor : cores) {
            assertEquals(0, cor);
        }
        assertTrue(Validador.coloracaoValida(g, cores));
        assertTrue(coresConsecutivasSemLacunas(cores));
    }

    @Test
    public void deveColorirEstrelaComecandoPeloCentro() {
        // Vértice 3 é o centro (grau 3); vértices 0, 1 e 2 são folhas (grau 1)
        Grafo g = new Grafo(4);
        g.adicionarAresta(0, 3);
        g.adicionarAresta(1, 3);
        g.adicionarAresta(2, 3);

        WelshPowell wp = new WelshPowell();
        int[] cores = wp.colorir(g);

        // Como o vértice 3 tem o maior grau, deve ser colorido primeiro com a cor 0
        assertEquals(0, cores[3]);
        assertEquals(1, cores[0]);
        assertEquals(1, cores[1]);
        assertEquals(1, cores[2]);
        assertEquals(2, quantidadeCoresDistintas(cores));
        assertTrue(Validador.coloracaoValida(g, cores));
        assertTrue(coresConsecutivasSemLacunas(cores));
    }

    @Test
    public void deveColorirCicloComQuatroVertices() {
        Grafo g = new Grafo(4);
        g.adicionarAresta(0, 1);
        g.adicionarAresta(1, 2);
        g.adicionarAresta(2, 3);
        g.adicionarAresta(3, 0);

        WelshPowell wp = new WelshPowell();
        int[] cores = wp.colorir(g);

        assertEquals(2, quantidadeCoresDistintas(cores));
        assertTrue(Validador.coloracaoValida(g, cores));
        assertTrue(coresConsecutivasSemLacunas(cores));
    }

    @Test
    public void deveColorirCicloImparComTresCores() {
        Grafo g = new Grafo(5);
        g.adicionarAresta(0, 1);
        g.adicionarAresta(1, 2);
        g.adicionarAresta(2, 3);
        g.adicionarAresta(3, 4);
        g.adicionarAresta(4, 0);

        WelshPowell wp = new WelshPowell();
        int[] cores = wp.colorir(g);

        assertEquals(3, quantidadeCoresDistintas(cores));
        assertTrue(Validador.coloracaoValida(g, cores));
        assertTrue(coresConsecutivasSemLacunas(cores));
    }

    @Test
    public void deveUsarQuatroCoresNoGrafoCompletoK4() {
        Grafo g = new Grafo(4);
        g.adicionarAresta(0, 1);
        g.adicionarAresta(0, 2);
        g.adicionarAresta(0, 3);
        g.adicionarAresta(1, 2);
        g.adicionarAresta(1, 3);
        g.adicionarAresta(2, 3);

        WelshPowell wp = new WelshPowell();
        int[] cores = wp.colorir(g);

        assertEquals(4, quantidadeCoresDistintas(cores));
        assertTrue(Validador.coloracaoValida(g, cores));
        assertTrue(coresConsecutivasSemLacunas(cores));
    }

    private int quantidadeCoresDistintas(int[] cores) {
        Set<Integer> conjunto = new HashSet<>();
        for (int cor : cores) {
            conjunto.add(cor);
        }
        return conjunto.size();
    }

    private boolean coresConsecutivasSemLacunas(int[] cores) {
        if (cores.length == 0) {
            return true;
        }
        int maxCor = -1;
        boolean[] usadas = new boolean[cores.length];
        for (int cor : cores) {
            if (cor < 0 || cor >= cores.length) {
                return false;
            }
            usadas[cor] = true;
            if (cor > maxCor) {
                maxCor = cor;
            }
        }
        for (int i = 0; i <= maxCor; i++) {
            if (!usadas[i]) {
                return false;
            }
        }
        return true;
    }
}