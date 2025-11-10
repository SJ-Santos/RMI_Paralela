package servidor;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class OperacoesImpl extends UnicastRemoteObject implements Operacoes {

    public OperacoesImpl() throws RemoteException {
        super();
    }

    @Override
    public int soma(int a, int b) throws RemoteException {
        return a + b;
    }
}
