package cliente;
import servidor.Operacoes;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Cliente {

    public static Operacoes conectar() throws Exception {
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);
        return (Operacoes) registry.lookup("Operacoes");
    }
}

