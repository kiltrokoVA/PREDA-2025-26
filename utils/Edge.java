
/*
* Esta clase representa una arista en el grafo, con sus nodos y coste correspondiente.
* Implementa la clase Comparable para permitir la comparación de objetos Integer del coste de cada arista.
* 
*/

package utils;

public class Edge {
    
    private int iNode;
    private int jNode;
    private int cost;

    /*
    * Constructor de la clase Edge (Arista), que representa una arista en un grafo.
    * @param iNode: Nodo i arista.
    * @param jNode: Nodo j arista.
    * @param cost: Costo de la arista --> (i*j) mod y.
    */
    public Edge(int iNode, int jNode, int cost) {
        this.iNode = iNode;
        this.jNode = jNode;
        this.cost = cost;
    }
    
    /*
    * Getters de la clase Edge (Arista)
    * @return:  iNode, jNode, coste respectivamente.
    */
    public int getINode() {return iNode;}

    public int getJNode() {return jNode;}

    public int getCost() {return cost;}
}