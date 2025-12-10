/*
* Esta clase representa el grafo con el que vamos a implementar el algoritmo de Prim.
* Contiene el número de nodos, el nodo raíz y todas las aristas en una lista.
*/

package utils;

/*
* El paquete java.io contiene clases para la ES del sistema a través de streams de datos, 
* serialización y archivos del sistema.
*/
import java.io.BufferedReader; //Lee texto desde un stream de entrada a través de un búfer de caracteres.
import java.io.File;
import java.io.FileReader; //Lee texto desde archivos de caracteres usando un buffer.
import java.io.IOException; //Excepción lanzada cuando ocurre un error de ES.
import java.lang.Math; //Para comparar el valor de los nodos y rellenar la matriz de adyacencia 


public class Graph {

    /*
    * Atributos de la clase Graph (Grafo)
    */
    private int[][] edgesMatrix; //Matriz de enteros
    private int nNodes; //Número de nodos del grafo
    private int yMod; //Módulo para calcular coste
    private int rootNode; //Nodo raíz
    

    public Graph(String filePath) throws IOException {
        readFile(filePath);
    }

    /*
    * Método privado para leer el fichero de entrada y construir el grafo.
    * Accedemos a la función desde el constructor de la clase Graph.
    * @param filePath: Ruta del fichero de entrada.
    */
    private void readFile(String filePath) throws IOException {

        File file = new File(filePath);
        /*
        * Se intenta crear un reader para el fichero de entrada.
        */
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            /*
            * Leemos la primera línea para obtener nNodes (cantidad de nodos) y yMod (módulo)
            * Si no hay línea, lanzamos una excepción indicando que no hay solución.
            */
            String line = br.readLine();
            if (line == null) throw new IOException("Sin solución");

            /*
            * Con .trim() eliminamos espacios en blanco al inicio y final de la línea.
            * Con .split("\\s+") dividimos la línea en partes usando espacios en blanco como separadores.
            * Nos queda un Array de Strings con los dos números de la primera línea.
            * Convertimos esos Strings a enteros y los asignamos a nNodes e yMod respectivamente.
            */
            String[] header = line.trim().split("\\s+");
            this.nNodes = Integer.parseInt(header[0]); //Número de nodos
            this.yMod = Integer.parseInt(header[1]); //Módulo para cálculo de costes de aristas

            /*
            * Se construye la matriz de adyacencia con N+1 para poder indexar desde 1.
            */
            this.edgesMatrix = new int[nNodes+1][nNodes+1];

            /*
            * Si es primera línea, tomamos el nodo raíz del primer número de la línea.
            */
           boolean isFirstLine = true;

           /*
           * Con la clase BufferedReader leemos línea a línea hasta que no haya más líneas.
           * Considera una línea terminada cuando encuentra un salto de línea (\n) o el final del fichero.
           * Iteramos mientras la línea leída no sea null (fin del fichero).
           */
           while ((line = br.readLine()) != null) {

            line = line.trim();
            if (line.isEmpty()) continue; //Saltamos líneas vacías, pasamos a la siguiente iteración (línea).

            String[] parts = line.split("\\s+"); //Dividimos la línea en partes usando espacios en blanco como separadores de cada carácter.
            if (parts.length >= 3) {
                int iNode = Integer.parseInt(parts[0]); //Nodo i de la arista
                int jNode = Integer.parseInt(parts[1]); //Nodo j de la arista
                int cost = Integer.parseInt(parts[2]); //Coste de la arista

                /*
                * Añadimos los elementos a la matriz a medida que vamos extrayendo...
                * Añadimos los costes a la matriz con el nodo i menor que el nodo j, para rellenar sobre la diagonal principal
                * no considerar bucles.
                */
               if(iNode != jNode) {
                int min = Math.min(iNode,jNode);
                int max = Math.max(iNode,jNode);
                edgesMatrix[min][max] = cost;
               }
               

                /*
                * Si es la primera línea de aristas, tomamos el nodo raíz del primer nodo del
                * archivo de entrada.
                */
                if (isFirstLine) {
                    this.rootNode = iNode;
                    isFirstLine = false;
                } 
                
                
            }
           }    
        }
    }

    /*
    * Getters de la clase Graph (Grafo)
    * @return: nNodes, yMod, rootNode, y aristas de cada nodo, respectivamente.
    */

    public int getNNodes() {return this.nNodes;}
    public int getYMod() {return this.yMod;}
    public int getRootNode() {return this.rootNode;}
    public int[][] getEdges() {return this.edgesMatrix;}
}