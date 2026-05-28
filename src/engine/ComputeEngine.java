package engine;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import compute.Compute;
import compute.Task;

public class ComputeEngine implements Compute {

    public ComputeEngine() {
        super();
    }

    @Override
    public <T> T executeTask(Task<T> t) throws RemoteException {
        System.out.println("Executing task: " + t.getClass().getName());
        return t.execute(); //Виконання обчислювального завдання клієнта
    }

    public static void main(String[] args) {
        //Встановлення менеджера безпеки
        if (System.getSecurityManager() == null) {
            System.setSecurityManager(new SecurityManager());
        }
        try {
            String name = "Compute";
            Compute engine = new ComputeEngine();

            //експорт віддаленого об'єкта (0 - автовибір анонімного порту)
            Compute stub = (Compute) UnicastRemoteObject.exportObject(engine, 0);

            //реєстрація у локальному RMI реєстрі
            Registry registry = LocateRegistry.getRegistry();
            registry.rebind(name, stub);

            System.out.println("ComputeEngine is ready to work");
        } catch (RemoteException e) {
            System.err.println("ComputeEngine exception:");
            e.printStackTrace();
        }
    }
}