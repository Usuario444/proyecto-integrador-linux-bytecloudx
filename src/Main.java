import cpu.SimuladorCPU;
import disco.SimuladorDisco;
import memoria.SimuladorMemoria;
import util.ConsolaUtil;

import java.util.Scanner;

/**
 * Punto de entrada principal para el Simulador de Sistemas Operativos (SimuladorSO).
 * Gestiona el menú de navegación principal y delega a los módulos correspondientes.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsolaUtil consola = new ConsolaUtil(scanner);
        SimuladorCPU simuladorCPU = new SimuladorCPU(consola);
        SimuladorMemoria simuladorMemoria = new SimuladorMemoria(consola);
        SimuladorDisco simuladorDisco = new SimuladorDisco(consola);

        System.out.println("=================================================================");
        System.out.println("          SIMULADOR DE SISTEMAS OPERATIVOS (SimuladorSO)        ");
        System.out.println("   Planificación de CPU | Reemplazo de Páginas | Disco           ");
        System.out.println("=================================================================");

        boolean salir = false;
        while (!salir) {
            System.out.println("\n----------------------- MENÚ PRINCIPAL -------------------------");
            System.out.println("1. Planificación de CPU (FCFS y Round Robin)");
            System.out.println("2. Reemplazo de Páginas en Memoria (FIFO)");
            System.out.println("3. Planificación de Disco (FCFS y SSTF)");
            System.out.println("4. Salir del programa");
            System.out.println("----------------------------------------------------------------");

            int opcion = consola.leerEntero("Seleccione una opción (1-4): ", 1, 4);

            switch (opcion) {
                case 1 -> simuladorCPU.iniciar();
                case 2 -> simuladorMemoria.iniciar();
                case 3 -> simuladorDisco.iniciar();
                case 4 -> {
                    System.out.println("\nCerrando SimuladorSO. ¡Hasta luego!");
                    salir = true;
                }
            }
        }

        scanner.close();
    }
}
