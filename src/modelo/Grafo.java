package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Grafo {
    private int qtdArestas;
    private final int qtdVertices;
    private final List<List<Integer>> adjacencia;

    public Grafo(int qtdVertices) {
        this.qtdArestas = 0;
        this.qtdVertices = qtdVertices;
        this.adjacencia = new ArrayList<>(qtdVertices);
        for (int i = 0; i < qtdVertices; i++) {
            adjacencia.add(new ArrayList<>());
        }
    }

    private boolean verticeValido(int V) {
        //O vértice deve ser positivo e pertencer ao grafo
        return V >= 0 && V < this.qtdVertices;
    }

    public boolean temAresta(int V1, int V2) {
        if (this.verticeValido(V1) && this.verticeValido(V2) && this.adjacencia.get(V1).contains(V2)) {
            return true;
        }    

        return false;
    }

    public void adicionarAresta(int V1, int V2) {
       //Não permite laços ou arestas duplicadas 
       if (this.verticeValido(V1) && this.verticeValido(V2)) {
           if (V1 == V2 || this.temAresta(V1, V2)) { 
               return;
           }

           this.adjacencia.get(V1).add(V2);
           this.adjacencia.get(V2).add(V1);
           this.qtdArestas += 1;
       } 

       return;
    }

    public void adicionarArestaRapida(int V1, int V2) {
        this.adjacencia.get(V1).add(V2);
        this.adjacencia.get(V2).add(V1);
        this.qtdArestas += 1;
    }

    public List<Integer> getVizinhos(int V){
        if (this.verticeValido(V)) {
            return Collections.unmodifiableList(this.adjacencia.get(V));
        } else {
            throw new IllegalArgumentException("Vértice inválido!");
        }         
    }

    public int getGrau(int V) { 
        if (this.verticeValido(V)) {
            return this.adjacencia.get(V).size();
        } else {
            throw new IllegalArgumentException("Vértice inválido!");
        } 
    }

    public int getQuantidadeVertices(){
        return this.qtdVertices;
    }

    public int getQuantidadeArestas() {
        return this.qtdArestas;
    }

    public void imprimirGrafo() {
        for (int i = 0; i < this.getQuantidadeVertices(); i++) {
            System.out.println("[" + i + "] -> " + adjacencia.get(i));
        }
    }
    
}
