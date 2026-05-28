package compute;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Compute extends Remote {
    //приймає завдання, виконує його та повертає результат
    <T> T executeTask(Task<T> t) throws RemoteException;
}