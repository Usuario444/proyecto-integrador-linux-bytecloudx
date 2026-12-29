package disco;

import util.ConsolaUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Módulo de interfaz y orquestación para la planificación de disco.
 * Gestiona la interacción por consola y delega la ejecución a los planificadores.
 */
public class SimuladorDisco {

    public static final int MIN_CILINDRO = 0;
    public static final int MAX_CILINDRO = 199;

    private final ConsolaUtil consola;
    private final PlanificadorDisco fcfs;
    private final PlanificadorDisco sstf;

    public SimuladorDisco(ConsolaUtil consola) {
        this.consola = consola;
        this.fcfs = new FCFSDisco();
        this.sstf = new SSTFDisco();
    }

    public void iniciar() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n=======================================================");
            System.out.println("            PLANIFICACIÓN DE DISCO");
            System.out.println("          Rango de cilindros: " + MIN_CILINDRO + " a " + MAX_CILINDRO);
            System.out.println("=======================================================");
            System.out.println("1. Ingresar posición inicial y solicitudes manualmente");
            System.out.println("2. Cargar caso de prueba predefinido (Ejemplo académico)");
            System.out.println("3. Volver al menú principal");
            System.out.println("=======================================================");

            int opcion = consola.leerEntero("Seleccione una opción (1-3): ", 1, 3);

            switch (opcion) {
                case 1 -> ejecutarSimulacionManual();
                case 2 -> ejecutarCasoPredefinido();
                case 3 -> volver = true;
            }
        }
    }

    private void ejecutarSimulacionManual() {
        System.out.println("\n--- Ingreso Manual de Planificación de Disco ---");
        int cabezalInicial = consola.leerEntero(
                "Posición inicial del cabezal (" + MIN_CILINDRO + " - " + MAX_CILINDRO + "): ",
                MIN_CILINDRO, MAX_CILINDRO);

        System.out.println("Ingrese las solicitudes de cilindros separadas por espacios o comas (ej. 98, 183, 37, 122):");
        int[] valores = consola.leerSecuenciaEnteros("Solicitudes: ", MIN_CILINDRO, MAX_CILINDRO);

        List<Integer> solicitudes = new ArrayList<>();
        for (int v : valores) {
            solicitudes.add(v);
        }

        ejecutarMenuAlgoritmos(cabezalInicial, solicitudes);
    }

    private void ejecutarCasoPredefinido() {
        System.out.println("\n--- Caso Predefinido (Silberschatz - Capítulo Planificación de Disco) ---");
        int cabezalInicial = 53;
        List<Integer> solicitudes = Arrays.asList(98, 183, 37, 122, 14, 124, 65, 67);

        System.out.println("Posición inicial del cabezal: " + cabezalInicial);
        System.out.println("Solicitudes en cola: " + solicitudes);

        ejecutarMenuAlgoritmos(cabezalInicial, solicitudes);
    }

    private void ejecutarMenuAlgoritmos(int cabezalInicial, List<Integer> solicitudes) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n----------------- ALGORITMOS DE DISCO ------------------");
            System.out.println("1. Ejecutar FCFS (First-Come, First-Served)");
            System.out.println("2. Ejecutar SSTF (Shortest Seek Time First)");
            System.out.println("3. Comparar ambos algoritmos (FCFS vs SSTF)");
            System.out.println("4. Volver al menú anterior");
            System.out.println("--------------------------------------------------------");

            int opcion = consola.leerEntero("Seleccione una opción (1-4): ", 1, 4);

            switch (opcion) {
                case 1 -> {
                    ResultadoDisco resultado = fcfs.planificar(cabezalInicial, solicitudes);
                    presentarResultado(resultado);
                    consola.esperarEnter("Presione Enter para continuar...");
                }
                case 2 -> {
                    ResultadoDisco resultado = sstf.planificar(cabezalInicial, solicitudes);
                    presentarResultado(resultado);
                    consola.esperarEnter("Presione Enter para continuar...");
                }
                case 3 -> {
                    ResultadoDisco resFcfs = fcfs.planificar(cabezalInicial, solicitudes);
                    ResultadoDisco resSstf = sstf.planificar(cabezalInicial, solicitudes);

                    presentarResultado(resFcfs);
                    presentarResultado(resSstf);
                    presentarComparacion(resFcfs, resSstf);
                    consola.esperarEnter("Presione Enter para continuar...");
                }
                case 4 -> volver = true;
            }
        }
    }

    private void presentarResultado(ResultadoDisco resultado) {
        System.out.println("\n=======================================================");
        System.out.println(" RESULTADOS: " + resultado.getNombreAlgoritmo());
        System.out.println("=======================================================");
        System.out.println("Cabezal inicial: " + resultado.getCabezalInicial());
        System.out.println("\nDetalle de movimientos:");
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-6s | %-16s | %-15s%n", "Paso", "Movimiento", "Desplazamiento");
        System.out.println("-------------------------------------------------------");

        for (PasoDisco p : resultado.getPasos()) {
            String mov = String.format("%3d -> %-3d", p.getOrigen(), p.getDestino());
            System.out.printf("Paso %-2d| %-16s | %3d cilindros%n",
                    p.getNumeroPaso(), mov, p.getDesplazamiento());
        }

        System.out.println("-------------------------------------------------------");
        System.out.println("Orden de atención: " + resultado.getRutaVisual());
        System.out.println("Desplazamiento total del cabezal: " + resultado.getDesplazamientoTotal() + " cilindros");
        System.out.println("=======================================================\n");
    }

    private void presentarComparacion(ResultadoDisco resFcfs, ResultadoDisco resSstf) {
        int totFcfs = resFcfs.getDesplazamientoTotal();
        int totSstf = resSstf.getDesplazamientoTotal();

        System.out.println("=================== RESUMEN COMPARATIVO ===============");
        System.out.println("Desplazamiento total FCFS: " + totFcfs + " cilindros");
        System.out.println("Desplazamiento total SSTF: " + totSstf + " cilindros");

        if (totFcfs > 0) {
            double ahorro = 100.0 * (totFcfs - totSstf) / totFcfs;
            if (ahorro > 0) {
                System.out.printf("Reducción de movimiento con SSTF: %.1f %% menos recorrido%n", ahorro);
            } else if (ahorro == 0) {
                System.out.println("Ambos algoritmos requirieron el mismo desplazamiento total.");
            } else {
                System.out.printf("En este caso particular FCFS requirió %.1f %% menos movimiento que SSTF.%n", Math.abs(ahorro));
            }
        }
        System.out.println("=======================================================\n");
    }
}
