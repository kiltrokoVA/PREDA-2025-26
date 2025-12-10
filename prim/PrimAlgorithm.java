package prim;

import java.util.List;
import java.util.ArrayList;

import utils.Edge;
import utils.Graph;

public class PrimAlgorithm {

    /*
    * Esta clase auxiliar representa el árbol de recubrimiento mínimo
    * obtenido al ejecutar el algoritmo de Prim.
    * Sería el equivalente 
    */
    public class TreeResult {

        public List<Edge> selectedEdges = new ArrayList<>(); //Lista de aristas seleccionadas en el árbol
        public int totalCost=0; //Coste total del árbol
    }

    /*
    * Método para ejecutar el algoritmo de Prim en un grafo dado. Recibe el grafo con todas las aristas y nodos.
    * @param graph: Grafo sobre el que se ejecuta el algoritmo de Prim. G=<N,A> en pseudocódigo.
    * @param showTrace: Booleano para indicar si se quiere mostrar el traza del algoritmo con [-t]
    * @return TreeResult: Lista con conjunto de aristas seleccionadas y coste total del árbol.
    */
    public TreeResult executeAlgo(Graph graph, boolean showTrace) {
        
        
        TreeResult AR = new TreeResult(); //Objeto con la lista AR y el costo total.
        int N = graph.getNNodes(); //Cantidad N de nodos.
        int initialNode = graph.getRootNode(); //Nodo inicial (raíz) del grafo.
        int [][] edges = graph.getEdges(); //Matriz de adyacencia.
      
        int [] minNode = new int[N+1]; //Indica el nodo de NA con menor coste a i.
        int [] minCost = new int[N+1]; //El coste del nodo i a dicho nodo.

        boolean [] visited = new boolean [N + 1];

        if (showTrace) {
            System.out.println("Traza:" + "\n" + "Nodo inicial: " + initialNode);
        }

        visited[initialNode] = true;
        minCost[initialNode] = -1;

        /*
        * Se inicializan los costes de las aristas del nodo inicial
        * Siempre debemos buscar en la matriz edges sobre la diagonal principal. Sino, nos dará un número
        * negativo o cero.
        */
        for (int i=1; i<=N; i++) { 
            if(i != initialNode){
                int files = Math.min(initialNode,i);
                int columns = Math.max(initialNode,i);

                minNode[i] = initialNode;
                minCost[i] = edges[files][columns];
            }
            
        }

        /*
        * Bucle principal se ejecuta N-1 veces.
        * Inicializamos min a un número muy alto (como el el pseudocódio de prim) para encontrar el coste mínimo.
        * Node será el nodo correspondiente al costo mínimo asociado.
        */
        for (int i=1; i<N; i++) {

            int min = Integer.MAX_VALUE;
            int node = -1; 

            /*
            * Bucle anidado, se ejecuta N veces.
            * Si el nodo no ha sido visitado, y su coste es menor al coste min guardado, se actualizan las variables.
            * Este bucle nos dará el nodo no visitado con el menor coste.
            */
            for(int j=1; j<=N; j++) {
                if(!visited[j] && minCost[j] < min && minCost[j] >= 0) {
                    min = minCost[j];
                    node = j;
                }
            }

            /*
            * En caso de una entrada mala, es decir, que no sea conexo el grafo, pues node sigue valiendo -1.
            * En dicho caso, se termina la ejecución del programa.
            */
            if (node == -1) {
                if(showTrace) {
                    System.out.println("Grafo no conexo. Terminando...");
                    break;
                }
            }

            /*
            * Se ha escogido la arista con menor coste desde el nodo inicial, la marcamos como visitado.
            * Se añade el nodo padre (minNode[node]) y el nuevo nodo padre para la siguiente búsqueda.
            */

            visited[node] = true;
            AR.selectedEdges.add(new Edge(minNode[node], node, min));
            AR.totalCost += min;
            minCost[node] = -1; //Ya no existe otra conexión hacía ese nodo. Solo podemos buscar conexión desde este nodo a otro.

            if(showTrace){
                System.out.println("Arista " + minNode[node] + " a " + node + " coste " + min);
            }

            /*
            * Bucle anidado, se ejecuta N veces.
            */
            for(int j=1; j<=N; j++) {

                if (j != node) {
                    int dist;
                    /*
                    * Aquí garantizamos que extraemos los costes de la matriz a partir de la parte superior de la diagonal principal.
                    * Tenemos aristas no dirigidas...
                    */
                    int files = Math.min(node, j);
                    int columns = Math.max(node,j);

                    dist = edges[files][columns]; 
                    
                    /*
                    * Se comprueba si la arista desde el nodo anterior a j tiene menor coste que la arista desde
                    * el nodo actual (node) a j. También se debe comprobar si el nodo j ya ha sido visitado,
                    * en dicho caso minCost[j] = -1.
                    */
                    if (dist < minCost[j] && minCost[j] != -1) {
                        minCost[j] = dist;
                        minNode[j] = node;
                    }
                }
            }
        }
        return AR;
    }
}