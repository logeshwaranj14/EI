public class CommandExecutor {
    private Rocket rocket;

    public CommandExecutor(Rocket rocket) {
        this.rocket = rocket;
    }

    public void execute(String command) {
        if (command.equalsIgnoreCase("start_checks")) {
            rocket.startChecks();
        } else if (command.equalsIgnoreCase("launch")) {
            rocket.launch();
        } else if (command.startsWith("fast_forward")) {
            String[] parts = command.split(" ");
            if (parts.length == 2) {
                try {
                    int seconds = Integer.parseInt(parts[1]);
                    rocket.fastForward(seconds);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number for fast forward.");
                }
            } else {
                System.out.println("Usage: fast_forward <seconds>");
            }
        } else {
            System.out.println("Unknown command: " + command);
        }
    }
}