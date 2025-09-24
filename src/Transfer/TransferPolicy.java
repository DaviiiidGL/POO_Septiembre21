package Transfer;

import Info.Jugador;
import Excepcions.*;


public class TransferPolicy {

    public double computePriceorThrow(Jugador Player) throws NotElegibleForTransferExcepcion{

        if (Player.getAge() < 10){
           throw new InvalidPlayerDataExcepcion("Edad inválida");
        }

        if (Player.getAge() > 50){
            throw new InvalidPlayerDataExcepcion("Jugador muy viejo");
        }

        return 10000;
    }
}
