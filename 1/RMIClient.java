import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClient {

     static void main(String[] args) {

        try {

            // Connect to registry
            Registry registry =
                    LocateRegistry.getRegistry("localhost", 1099);

            // Lookup remote object
            Calculator stub =
                    (Calculator) registry.lookup("CalculatorService");

            // Remote method calls
            int sum = stub.add(10, 20);

            int sub = stub.subtract(50, 30);

            // Display results
            System.out.println("Addition: " + sum);

            System.out.println("Subtraction: " + sub);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}