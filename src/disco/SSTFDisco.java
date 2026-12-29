package disco;

import java.util.ArrayList;
import java.util.List;

/**
 * Algoritmo SSTF (Shortest Seek Time First) para planificación de disco.
 * Atiende en cada iteración la solicitud más cercana a la posición actual del cabezal.
 */
public class SSTFDisco implements PlanificadorDisco {

    @Override
    public String getNombre() {
        return "SSTF (Shortest Seek Time First)";
    }

    @Override
    public ResultadoDisco planificar(int cabezalInicial, List<Integer> solicitudes) {
        List<Integer> pendientes = new ArrayList<>(solicitudes);
        List<Integer> orden = new ArrayList<>();
        List<PasoDisco> pasos = new ArrayList<>();
        int actual = cabezalInicial;
        int desplazamientoTotal = 0;
        int paso = 1;

        while (!pendientes.isEmpty()) {
            int mejorIndice = 0;
            int menorDistancia = Math.abs(pendientes.get(0) - actual);

            for (int i = 1; i < pendientes.size(); i++) {
                int dist = Math.abs(pendientes.get(i) - actual);
                if (dist < menorDistancia) {
                    menorDistancia = dist;
                    mejorIndice = i;
                }
            }

            int destino = pendientes.remove(mejorIndice);
            PasoDisco pasoDisco = new PasoDisco(paso++, actual, destino);
            pasos.add(pasoDisco);
            desplazamientoTotal += pasoDisco.getDesplazamiento();
            actual = destino;
            orden.add(destino);
        }

        return new ResultadoDisco(getNombre(), cabezalInicial, orden, pasos, desplazamientoTotal);
    }
}
