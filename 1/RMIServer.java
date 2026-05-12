import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

 class RMIServer {

    public static void main(String[] args) {

        try {

            // Create remote object
            CalculatorImpl obj = new CalculatorImpl();

            // Start registry on port 1099
            Registry registry =
                    LocateRegistry.createRegistry(1099);

            // Bind object with name
            registry.rebind("CalculatorService", obj);

            System.out.println("RMI Server Started...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}