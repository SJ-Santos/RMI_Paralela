package cliente;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import servidor.Operacoes;

public class Cliente {
    public Operacoes conectar() {
        int tentativas = 10;
        for (int i = 0; i < tentativas; i++) {
            try {
                Registry registry = LocateRegistry.getRegistry("localhost", 1099);
                return (Operacoes) registry.lookup("Operacoes");
            } catch (Exception e) {
                System.out.println("Tentativa " + (i + 1) + " falhou. Aguardando...");
                try {
                    Thread.sleep(1000); // Espera 1 segundo entre tentativas
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        throw new RuntimeException("Não foi possível conectar ao servidor após " + tentativas + " tentativas");
    }
}