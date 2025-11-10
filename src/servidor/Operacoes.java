
package servidor;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Operacoes extends Remote {
    public int soma(int a, int b) throws RemoteException;
}
