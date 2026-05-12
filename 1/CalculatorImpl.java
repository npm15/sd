import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class CalculatorImpl extends UnicastRemoteObject
        implements Calculator {

    protected CalculatorImpl() throws RemoteException {
        super();
    }

    @Override
    public int add(int a, int b) throws RemoteException {

        System.out.println("Thread handling add(): "
                + Thread.currentThread().getName());

        return a + b;
    }

    @Override
    public int subtract(int a, int b) throws RemoteException {

        System.out.print("Thread handling subtract(): "
                + Thread.currentThread().getName() + ",");
        
         System.out.println(" time  : "
                + java.time.LocalTime.now());
        return a - b;
    }
}