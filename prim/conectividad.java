package prim;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import utils.Edge;
import utils.Graph;

public class conectividad {

    /*
    *
    */
    public static void main(String[] args) throws IOException {

        boolean trace = false;
        String inputFile = null;
        String outputFile = null;

        /*
        * Pasamos todos los string parámetro a minúscula...
        * Si no se ha ingresado nada, mostramos el menú de ayuda automáticamente
        */
        if (args.length != 0) {

            for (int i=0; i < args.length; i++) {
                
                args[i].toLowerCase();
            }
        }else {
            showHelpMenu();
        }

        /*
        * Ahora se interpreta el contenido de los argumentos entregados en la línea de comandos...
        * almacenados en String[] args
        */
        for(String arg : args) {

            if(arg.equals("-h")) {
                showHelpMenu(); 
                return;
            }else if (arg.equals("-t")) {
                trace = true;
            }else {
                if (inputFile == null){
                    inputFile = arg;
                }else if (outputFile == null) {
                    outputFile = arg;
                }
            }
        }

        /*
        * Si no hay fichero de entrada, no se puede ejecutar el programa,
        * mostramos el menú de ayuda.
        */
        if (inputFile == null) {
            System.out.println("\nNo hay fichero de entrada");
            showHelpMenu();
            return;
        }

        /*
        * Ejecutamos el algoritmo con el fichero de entrada y con traza si es que se 
        * hubiese solicitado.
        * 
        * Pueden haber errores críticos al utilizar el fichero de salida,
        * usamos un try catch
        */

        try {
            Graph graph = new Graph(inputFile);

            PrimAlgorithm prim = new PrimAlgorithm();
            PrimAlgorithm.TreeResult tree = prim.executeAlgo(graph,trace);

            if(outputFile == null){
                writeOutput(tree);
            }else {
                writeOutputFile(outputFile, tree);
            }

        }catch (Exception e) {System.out.println("Algo ha salido mal...");}
    }

    private static void  writeOutput(PrimAlgorithm.TreeResult t){
        System.out.println(t.totalCost);

        for (Edge e : t.selectedEdges) {
            System.out.println (e.getINode() + " " + e.getJNode() + " " + e.getCost());
        }

    }

    private static void writeOutputFile(String fileRoute, PrimAlgorithm.TreeResult t) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileRoute));

            writer.write(t.totalCost + "\n");

            for (Edge e : t.selectedEdges) {
                writer.write(e.getINode() + " " + e.getJNode() + " " + e.getCost() + "\n");
            }
            writer.close();

        }catch (IOException e) {e.printStackTrace();}
        
    }


    /*
    * Método static para mostrar el menu de ayuda cuando no haya entrada o se use la flag "-h"
    */
    private static void showHelpMenu() {
        System.out.println("\nSINTAXIS: conectividad [-t] [-h] [fichero entrada] [fichero salida]");
        System.out.printf("%s %35s\n", "-t", "Traza cada paso");
        System.out.printf("%s %38s\n", "-h", "Muestra esta ayuda");
        System.out.printf("%s %43s\n", "[fichero entrada]", "Valores n,y, las conexiones y su coste");
        System.out.printf("%s %58s\n", "[fichero salida]", "Conexiones seleccionadas, su coste y el coste total\n");
    }
}