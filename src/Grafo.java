import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grafo {
    private Map<String, List<String>> vertices;

    public Grafo() {
        vertices = new HashMap<>();
    }

    public void agregarVertices(String vertice){
        vertices.putIfAbsent(vertice,new ArrayList<>());
    }

    public void agregarAristas(String a1, String a2){
        vertices.get(a1).add(a2); //Dirigido
        // vertices.get(a2).add(a1); No dirigido
    }

    public List<String> obtenerAdyacente(String v){
        return vertices.get(v);
    }

    public void imprimirGrafo(){
        for (String vertice : vertices.keySet()){
            System.out.print(vertice + " -> ");
            for (String adVertice : vertices.get(vertice)){
                System.out.print(adVertice);
            }
        }
        System.out.println();
    }

    public static void main (String[]args){
        Grafo grafo = new Grafo();
        grafo.agregarVertices("A");
        grafo.agregarVertices("T");
        grafo.agregarVertices("X");
        grafo.agregarVertices("Z");
        grafo.agregarAristas("A","T");
        grafo.agregarAristas("A","X");
        grafo.agregarAristas("A","Z");
        grafo.agregarAristas("X","Z");
        grafo.agregarAristas("T","X");

        grafo.imprimirGrafo();

    }

}
