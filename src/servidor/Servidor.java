package servidor;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Servidor {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.createRegistry(1099);

        OperacoesImpl op = new OperacoesImpl();
        registry.rebind("Operacoes", op);

        System.out.println("Servidor RMI iniciado...");
    }
}
