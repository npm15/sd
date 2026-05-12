import java.io.*;
import java.net.*;
import java.util.*;

class BerkeleyServer {

    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(5000);

        System.out.println("Coordinator Server Started...");

        List<Socket> clients = new ArrayList<>();
        List<Integer> times = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Clients : ");
        int numberOfClients = sc.nextInt();

        // Server time input
        System.out.print("Enter Server Hours   : ");
        int hours = sc.nextInt();

        System.out.print("Enter Server Minutes : ");
        int minutes = sc.nextInt();

        // Convert server time into total minutes
        int serverTime = (hours * 60) + minutes;

        // Accept client connections
        for (int i = 0; i < numberOfClients; i++) {

            Socket socket = serverSocket.accept();

            clients.add(socket);

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            int clientTime =
                    Integer.parseInt(br.readLine());

            times.add(clientTime);

            // Convert client time for display
            int clientHours = clientTime / 60;
            int clientMinutes = clientTime % 60;

            System.out.println("Received Time from Client "
                    + (i + 1) + " : "
                    + String.format("%02d:%02d",
                    clientHours, clientMinutes));
        }

       int sum = serverTime;

int validClocks = 1; // server itself

int threshold = 30; // allowed difference in minutes

for (int time : times) {

    // compare directly in minutes
    if(Math.abs(serverTime - time)
            <= threshold) {

        sum += time;

        validClocks++;
    }
    else {

        int h = time / 60;
        int m = time % 60;

        System.out.println(
            "Faulty Clock Ignored : "
            + String.format("%02d:%02d", h, m)
        );
    }
}

// Calculate average using only valid clocks
int average = sum / validClocks;

        int avgHours = average / 60;
        int avgMinutes = average % 60;

        System.out.println("Average Time : "
                + String.format("%02d:%02d",
                avgHours, avgMinutes));

        // Send adjustments to clients
        for (int i = 0; i < numberOfClients; i++) {

            int adjustment = average - times.get(i);

            PrintWriter pw = new PrintWriter(
                    clients.get(i).getOutputStream(),
                    true);

            pw.println(adjustment);

            System.out.println("Sent Adjustment to Client "
                    + (i + 1) + " : "
                    + adjustment + " minutes");
        }

        // Server adjustment
        int serverAdjustment =
                average - serverTime;

        System.out.println("Server Adjustment : "
                + serverAdjustment + " minutes");

        // Final synchronized server time
        int synchronizedServerTime =
                serverTime + serverAdjustment;

        int syncHours =
                synchronizedServerTime / 60;

        int syncMinutes =
                synchronizedServerTime % 60;

        System.out.println("Synchronized Server Time : "
                + String.format("%02d:%02d",
                syncHours, syncMinutes));

        serverSocket.close();
    }
}