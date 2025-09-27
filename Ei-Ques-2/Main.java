import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Rocket rocket = new Rocket();
        CommandExecutor executor = new CommandExecutor(rocket);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Rocket Launch Simulator!");
        System.out.println("Available commands: start_checks | launch | fast_forward X | exit");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting simulator.");
                break;
            }
            executor.execute(input);
        }

        scanner.close();
    }
}