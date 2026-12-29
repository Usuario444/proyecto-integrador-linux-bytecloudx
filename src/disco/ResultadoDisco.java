package disco;

import java.util.Collections;
import java.util.List;

/**
 * Encapsula los resultados de la planificación de disco.
 */
public class ResultadoDisco {
    private final String nombreAlgoritmo;
    private final int cabezalInicial;
    private final List<Integer> ordenAtencion;
    private final List<PasoDisco> pasos;
    private final int desplazamientoTotal;

    public ResultadoDisco(String nombreAlgoritmo, int cabezalInicial, List<Integer> ordenAtencion, List<PasoDisco> pasos, int desplazamientoTotal) {
        this.nombreAlgoritmo = nombreAlgoritmo;
        this.cabezalInicial = cabezalInicial;
        this.ordenAtencion = Collections.unmodifiableList(ordenAtencion);
        this.pasos = Collections.unmodifiableList(pasos);
        this.desplazamientoTotal = desplazamientoTotal;
    }

    public String getNombreAlgoritmo() {
        return nombreAlgoritmo;
    }

    public int getCabezalInicial() {
        return cabezalInicial;
    }

    public List<Integer> getOrdenAtencion() {
        return ordenAtencion;
    }

    public List<PasoDisco> getPasos() {
        return pasos;
    }

    public int getDesplazamientoTotal() {
        return desplazamientoTotal;
    }

    public String getRutaVisual() {
        StringBuilder sb = new StringBuilder(String.valueOf(cabezalInicial));
        for (int cil : ordenAtencion) {
            sb.append(" -> ").append(cil);
        }
        return sb.toString();
    }
}
