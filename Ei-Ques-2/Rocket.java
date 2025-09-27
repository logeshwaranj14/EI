public class Rocket {
    private String stage = "Pre-Launch";
    private int fuel = 100;
    private int altitude = 0;
    private int speed = 0;
    private boolean checksComplete = false;
    private boolean launched = false;

    public void startChecks() {
        if (checksComplete) {
            System.out.println("Pre-launch checks already completed.");
            return;
        }
        checksComplete = true;
        System.out.println("All systems are 'Go' for launch.");
    }

    public void launch() {
        if (!checksComplete) {
            System.out.println("Cannot launch without pre-launch checks.");
            return;
        }
        if (launched) {
            System.out.println("Rocket already launched.");
            return;
        }
        stage = "Stage 1";
        launched = true;
        System.out.println("Launching rocket...");
        updateStatus();
    }

    public void fastForward(int seconds) {
        if (!launched) {
            System.out.println("Rocket has not launched yet.");
            return;
        }

        for (int i = 1; i <= seconds; i++) {
            if (fuel <= 0) {
                System.out.println("Mission Failed due to insufficient fuel.");
                return;
            }

            fuel -= 2;
            altitude += 10;
            speed += 100;

            if (altitude >= 100 && stage.equals("Stage 1")) {
                stage = "Stage 2";
                System.out.println("Stage 1 complete. Separating stage. Entering Stage 2.");
            }

            if (altitude >= 200) {
                System.out.println("Orbit achieved! Mission Successful.");
                return;
            }

            updateStatus();
        }
    }

    private void updateStatus() {
        System.out.println("Stage: " + stage + ", Fuel: " + fuel + "%, Altitude: " + altitude + " km, Speed: " + speed + " km/h");
    }
}