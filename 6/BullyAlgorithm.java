
import java.util.Scanner;

public class BullyAlgorithm {

    static boolean[] active;
    static int coordinator;
    static int n;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        n = sc.nextInt();

        active = new boolean[n + 1];

        // Initially all processes are active
        for (int i = 1; i <= n; i++) {
            active[i] = true;
        }

        coordinator = n;

        System.out.println(
            "\nProcess " + coordinator +
            " is the initial coordinator."
        );

        int choice;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Crash Current Leader");
            System.out.println("2. Start Election");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    if (active[coordinator]) {

                        active[coordinator] = false;

                        System.out.println(
                            "\nCoordinator Process "
                            + coordinator +
                            " has crashed."
                        );

                    } else {

                        System.out.println(
                            "\nCoordinator already crashed."
                        );
                    }

                    break;

                case 2:

                    System.out.print(
                        "\nEnter process ID to start election: "
                    );

                    int initiator = sc.nextInt();

                    if (initiator < 1 || initiator > n) {

                        System.out.println("Invalid Process ID.");
                    }

                    else if (!active[initiator]) {

                        System.out.println(
                            "Process is crashed. Cannot start election."
                        );
                    }

                    else {

                        bullyElection(initiator);

                        System.out.println(
                            "\nNew Coordinator is Process "
                            + coordinator
                        );
                    }

                    break;

                case 3:

                    System.out.println("\nExiting Program...");
                    break;

                default:

                    System.out.println("\nInvalid Choice.");
            }

        } while (choice != 3);

        sc.close();
    }

    static void bullyElection(int initiator) {

        coordinator = initiator;

        boolean higherProcessFound = false;

        for (int i = initiator + 1; i <= n; i++) {

            if (active[i]) {

                higherProcessFound = true;

                // Election message
                System.out.println(
                    "\nProcess " + initiator +
                    " sends ELECTION message to Process " + i
                );

                // OK response
                System.out.println(
                    "Process " + i +
                    " sends OK message to Process " + initiator
                );

                // Higher process starts election
                bullyElection(i);
                break;
            }
        }

        if (!higherProcessFound) {

            System.out.println(
                "\nProcess " + initiator +
                " becomes the NEW COORDINATOR."
            );

            coordinator = initiator;

            // Coordinator message to lower processes
            for (int i = 1; i <= n; i++) {

                if (active[i] && i != coordinator) {

                    System.out.println(
                        "Coordinator message sent from Process "
                        + coordinator +
                        " to Process " + i
                    );
                }
            }
        }
    }
}