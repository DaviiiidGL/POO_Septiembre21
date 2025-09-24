package Transfer;

import Transfer.TransferPolicy;
import Excepcions.*;
import Info.Equipo;
import Info.Jugador;

public class TransferService {
    private TransferPolicy policy;

    public TransferService(TransferPolicy policy) {
        this.policy = policy;
    }

    public static double sell(Jugador jugador, Equipo comprador) throws NotElegibleForTransferExcepcion {
        try {
            double precio = policy.computePriceorThrow(jugador);

            if (comprador.getBudget() < precio){
                throw new NotElegibleForTransferExcepcion("El equipo no tiene suficiente presupuesto");
            }

            Equipo equipoActual = jugador.getTeam();
            equipoActual.debit(precio);
            comprador.credit(precio);
            jugador.setTeam(comprador);

            return precio;

        } catch (InvalidPlayerDataExcepcion e) {
            System.out.println(e.getMessage());
        } catch (NotElegibleForTransferExcepcion e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }

}
