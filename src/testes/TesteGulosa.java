package testes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import heuristicas.Gulosa;
import modelo.Grafo;

public class TesteGulosa {

    @Test
    public void deveColorirArestaComDuasCores() {

        Grafo g = new Grafo(2);

        g.adicionarAresta(0, 1);

        Gulosa gulosa = new Gulosa();

        int[] cores = gulosa.colorir(g);

        assertNotEquals(cores[0], cores[1]);

        assertTrue(Validador.coloracaoValida(g, cores));
    }

    @Test
    public void deveColorirCaminhoComDuasCores() {

        Grafo g = new Grafo(4);

        g.adicionarAresta(0, 1);
        g.adicionarAresta(1, 2);
        g.adicionarAresta(2, 3);

        Gulosa gulosa = new Gulosa();

        int[] cores = gulosa.colorir(g);

        assertEquals(0, cores[0]);
        assertEquals(1, cores[1]);
        assertEquals(0, cores[2]);
        assertEquals(1, cores[3]);

        assertTrue(Validador.coloracaoValida(g, cores));
    }

    @Test
    public void deveColorirCicloComQuatroVertices() {

        Grafo g = new Grafo(4);

        g.adicionarAresta(0, 1);
        g.adicionarAresta(1, 2);
        g.adicionarAresta(2, 3);
        g.adicionarAresta(3, 0);

        Gulosa gulosa = new Gulosa();

        int[] cores = gulosa.colorir(g);

        assertEquals(2, quantidadeCoresDistintas(cores));

        assertTrue(Validador.coloracaoValida(g, cores));
    }

    @Test
    public void deveUsarTresCoresNoTriangulo() {

        Grafo g = new Grafo(3);

        g.adicionarAresta(0, 1);
        g.adicionarAresta(1, 2);
        g.adicionarAresta(0, 2);

        Gulosa gulosa = new Gulosa();

        int[] cores = gulosa.colorir(g);

        assertNotEquals(cores[0], cores[1]);
        assertNotEquals(cores[0], cores[2]);
        assertNotEquals(cores[1], cores[2]);

        assertEquals(3, quantidadeCoresDistintas(cores));

        assertTrue(Validador.coloracaoValida(g, cores));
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

        Gulosa gulosa = new Gulosa();

        int[] cores = gulosa.colorir(g);

        assertEquals(4, quantidadeCoresDistintas(cores));

        assertTrue(Validador.coloracaoValida(g, cores));
    }

    private int quantidadeCoresDistintas(int[] cores) {

        Set<Integer> conjunto = new HashSet<>();

        for (int cor : cores) {
            conjunto.add(cor);
        }

        return conjunto.size();
    }
}