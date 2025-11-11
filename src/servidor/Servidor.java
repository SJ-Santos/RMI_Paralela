package servidor;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Servidor {
    public static void main(String[] args) {
        try {
            System.out.println("=== INICIANDO SERVIDOR RMI ===");
            
            System.out.println("1. Criando objeto remoto...");
            OperacoesImpl op = new OperacoesImpl();
            
            System.out.println("2. Conectando ao registry na porta 1099...");
            Registry registry = LocateRegistry.getRegistry(1099);
            
            System.out.println("3. Registrando objeto 'Operacoes'...");
            registry.rebind("Operacoes", op);
            
            System.out.println("=== SERVIDOR PRONTO! ===");
            System.out.flush();
            
            // Manter o servidor rodando
            Object lock = new Object();
            synchronized (lock) {
                lock.wait();
            }
        } catch (Exception e) {
            System.err.println("=== ERRO NO SERVIDOR ===");
            e.printStackTrace();
        }
    }
}