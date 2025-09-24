package Excepcions;

public class InvalidPlayerDataExcepcion extends RuntimeException{
    public InvalidPlayerDataExcepcion() {
        super("Datos de jugador no validos");
    }

    public InvalidPlayerDataExcepcion(String message) {
        super(message);
    }
}
