package Excepcions;

public class NotElegibleForTransferExcepcion extends Exception {

    public NotElegibleForTransferExcepcion() {
        super("El jugador no es elegible");
    }

    public NotElegibleForTransferExcepcion(String message) {
        super(message);
    }
}