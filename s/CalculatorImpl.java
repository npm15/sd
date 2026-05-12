import java.rmi.*;
import java.rmi.server.*;
import java.rmi.registry.*;

public class CalculatorImpl extends UnicastRemoteObject implements Calculator
{
    // Constructor
    public CalculatorImpl() throws RemoteException
    {
        super();
    }

    // Methods implementation
    public int add(int a, int b) throws RemoteException
    {
        System.out.println("Addition Requested by Client");
        return a + b;
    }

    public int sub(int a, int b) throws RemoteException
    {
        System.out.println("Subtraction Requested by Client");
        return a - b;
    }

    public int mul(int a, int b) throws RemoteException
    {
        System.out.println("Multiplication Requested by Client");
        return a * b;
    }

    public int div(int a, int b) throws RemoteException
    {
        System.out.println("Division Requested by Client");
        return a / b;
    }

    // Main method
    public static void main(String args[])
    {
        try
        {
            CalculatorImpl obj = new CalculatorImpl();

            LocateRegistry.createRegistry(1099);

            Naming.rebind("CalculatorService", obj);

            System.out.println("Server Started...");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
