package disco;

/**
 * Representa un movimiento individual del cabezal entre dos cilindros.
 */
public class PasoDisco {
    private final int numeroPaso;
    private final int origen;
    private final int destino;
    private final int desplazamiento;

    public PasoDisco(int numeroPaso, int origen, int destino) {
        this.numeroPaso = numeroPaso;
        this.origen = origen;
        this.destino = destino;
        this.desplazamiento = Math.abs(destino - origen);
    }

    public int getNumeroPaso() {
        return numeroPaso;
    }

    public int getOrigen() {
        return origen;
    }

    public int getDestino() {
        return destino;
    }

    public int getDesplazamiento() {
        return desplazamiento;
    }
}
