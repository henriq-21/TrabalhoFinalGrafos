package testes;
import modelo.Grafo;

public class Validador {
    
    public static boolean coloracaoValida(Grafo grafo, int[] cores) {
        for(int v=0; v < grafo.getQuantidadeVertices(); v++) {
            for(int vizinho : grafo.getVizinhos(v)) {
                if (cores[v] == cores[vizinho]) {
                    return false;
                }
            }
        }
        return true;
    }
}
