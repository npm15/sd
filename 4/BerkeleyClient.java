import java.io.*;
import java.net.*;
import java.util.*;

class BerkeleyClient {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        BufferedReader br = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        PrintWriter pw = new PrintWriter(
                socket.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        // Take complete time input
        System.out.print("Enter Hours   : ");
        int hours = sc.nextInt();

        System.out.print("Enter Minutes : ");
        int minutes = sc.nextInt();

        // Convert time into total minutes
        int localTime = (hours * 60) + minutes;

        // Send time to server
        pw.println(localTime);

        // Receive adjustment
        int adjustment =
                Integer.parseInt(br.readLine());

        System.out.println("Adjustment Received : "
                + adjustment + " minutes");

        // Adjust time
        localTime += adjustment;

        // Convert back to HH:MM
        int newHours = localTime / 60;
        int newMinutes = localTime % 60;

        System.out.println("Synchronized Time : "
                + String.format("%02d:%02d",
                newHours, newMinutes));

        socket.close();
    }
}