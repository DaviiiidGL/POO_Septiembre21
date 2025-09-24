import Excepcions.*;
import Info.*;
import Transfer.*;


public class Main {
    public static void main(String[] args) {
        Equipo equipoM = new Equipo("Real Madrid", 10000000);
        Equipo equipoC = new Equipo("Manchester City", 20000000);
        Equipo equipoE = new Equipo("Envigado", 50000);

        Jugador jugador1 = new Jugador("Miguel Sanchcez", 25, 25, equipoM);
        Jugador jugador2 = new Jugador("Juan Perez", 20, 20, equipoC);
        Jugador jugador3 = new Jugador("David Hernandez", 6, 2, equipoE);

        double precioTransfewrencia = TransferService.sell(jugador1, equipoC);
    }
}
