import java.util.Scanner;

class Process {
    int id;
    boolean hasToken;

    Process(int id) {
        this.id = id;
        this.hasToken = false;
    }

    void executeCriticalSection() {
        System.out.println("Process P" + id + " is executing Critical Section");
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
        }
        System.out.println("Process P" + id + " exited Critical Section");
    }
}

 class TokenRing {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        Process[] processes = new Process[n];

        for (int i = 0; i < n; i++) {
            processes[i] = new Process(i);
        }

        // Initially token with process 0
        int token = 0;
        processes[token].hasToken = true;

        while (true) {

            System.out.println("\nToken is with Process P" + token);

            System.out.print("Does Process P" + token +
                    " want to enter Critical Section? (1 for Yes / 0 for No): ");

            int choice = sc.nextInt();

            if (choice == 1) {
                processes[token].executeCriticalSection();
            } else {
                System.out.println("Process P" + token +
                        " does not want to enter Critical Section");
            }

            // Pass token to next process
            processes[token].hasToken = false;
            token = (token + 1) % n;
            processes[token].hasToken = true;
        }
    }
}