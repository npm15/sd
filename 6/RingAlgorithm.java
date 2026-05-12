import java.util.Scanner;

public class RingAlgorithm {

    static boolean[] active;
    static int n;
    static int coordinator;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        n = sc.nextInt();

        active = new boolean[n + 1];

        // Initially all processes are active
        for (int i = 1; i <= n; i++) {

            active[i] = true;
        }

        // Highest process initially coordinator
        coordinator = n;

        System.out.println(
            "\nProcess " + coordinator +
            " is the initial coordinator."
        );

        int choice;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Crash Current Coordinator");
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

                        System.out.println(
                            "Invalid Process ID."
                        );
                    }

                    else if (!active[initiator]) {

                        System.out.println(
                            "Process is crashed. Cannot start election."
                        );
                    }

                    else {

                        ringElection(initiator);
                    }

                    break;

                case 3:

                    System.out.println(
                        "\nExiting Program..."
                    );

                    break;

                default:

                    System.out.println(
                        "\nInvalid Choice."
                    );
            }

        } while (choice != 3);

        sc.close();
    }

    static void ringElection(int initiator) {

        int current = initiator;

        int highest = initiator;

        System.out.println(
            "\nElection message started by Process "
            + initiator
        );

        // Election message circulation
        do {

            if(active[current]) {

                System.out.println(
                    "Process " + current +
                    " passes election message"
                );

                // Find highest active process
                if (current > highest) {

                    highest = current;
                }
            }

            else {

                System.out.println(
                    "Process " + current +
                    " is crashed and skipped"
                );
            }

            // Move to next process in ring
            current = (current % n) + 1;

        } while (current != initiator);

        // Highest active process becomes coordinator
        coordinator = highest;

        System.out.println(
            "\nProcess " + coordinator +
            " becomes NEW COORDINATOR."
        );

        // Coordinator message circulation
        current = coordinator;

        System.out.println(
            "\nCoordinator Message Passing:"
        );

        do {

            if(active[current] && current != coordinator) {

                System.out.println(
                    "Coordinator message passed to Process "
                    + current
                );
            }

            // Move to next process
            current = (current % n) + 1;

        } while (current != coordinator);
    }
}