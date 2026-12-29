package disco;

import java.util.List;

/**
 * Interfaz para los algoritmos de planificación del cabezal de disco.
 */
public interface PlanificadorDisco {
    String getNombre();
    ResultadoDisco planificar(int cabezalInicial, List<Integer> solicitudes);
}
