package cu.edu.estructura.main; // Eliminado 'main.java' para cumplir con el estándar Maven

import cu.edu.estructura.gui.MainFrame;
import cu.edu.estructura.logic.CountingSortManager;
import java.util.Arrays;

/**
 * Punto de entrada principal del sistema. 
 * Ejecuta pruebas de consola para validación y lanza la interfaz gráfica JavaFX.
 */
public class App {
    public static void main(String[] args) {
        // --- SECCIÓN DE PRUEBAS PARA EL INFORME (Consola) ---
        System.out.println("=== EJECUCIÓN DE PRUEBAS DE VALIDACIÓN ===");
        CountingSortManager manager = new CountingSortManager();

        // Escenario 1: Duplicados
        int[] data1 = {15, 2, 8, 2, 1};
        System.out.println("Entrada 1 (Duplicados): " + Arrays.toString(data1));
        System.out.println("Resultado 1: " + Arrays.toString(manager.sort(data1)));

        // Escenario 2: Negativos
        int[] data2 = {5, -2, 10, 0, -5};
        System.out.println("\nEntrada 2 (Negativos): " + Arrays.toString(data2));
        System.out.println("Resultado 2: " + Arrays.toString(manager.sort(data2)));
        
        System.out.println("\nIniciando interfaz gráfica...\n");

        // --- LANZAMIENTO DE LA INTERFAZ (JavaFX) ---
        MainFrame.main(args);
    }
}