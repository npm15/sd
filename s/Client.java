import java.rmi.*;
import java.util.Scanner;

public class Client
{
    public static void main(String args[])
    {
        try
        {
            Calculator c = (Calculator) Naming.lookup("rmi://localhost/CalculatorService");

            Scanner sc = new Scanner(System.in);

            int a, b;

            System.out.println("Enter First Number:");
            a = sc.nextInt();

            System.out.println("Enter Second Number:");
            b = sc.nextInt();

            System.out.println("Addition = " + c.add(a,b));

            System.out.println("Subtraction = " + c.sub(a,b));

            System.out.println("Multiplication = " + c.mul(a,b));

            System.out.println("Division = " + c.div(a,b));
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
