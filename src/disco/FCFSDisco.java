package disco;

import java.util.ArrayList;
import java.util.List;

/**
 * Algoritmo FCFS (First-Come, First-Served) para planificación de disco.
 * Atiende las solicitudes en el orden exacto de llegada.
 */
public class FCFSDisco implements PlanificadorDisco {

    @Override
    public String getNombre() {
        return "FCFS (First-Come, First-Served)";
    }

    @Override
    public ResultadoDisco planificar(int cabezalInicial, List<Integer> solicitudes) {
        List<Integer> orden = new ArrayList<>(solicitudes);
        List<PasoDisco> pasos = new ArrayList<>();
        int actual = cabezalInicial;
        int desplazamientoTotal = 0;
        int paso = 1;

        for (int destino : orden) {
            PasoDisco pasoDisco = new PasoDisco(paso++, actual, destino);
            pasos.add(pasoDisco);
            desplazamientoTotal += pasoDisco.getDesplazamiento();
            actual = destino;
        }

        return new ResultadoDisco(getNombre(), cabezalInicial, orden, pasos, desplazamientoTotal);
    }
}
