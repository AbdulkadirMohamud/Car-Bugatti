public class Bugatti implements Runnable {

    private final String model;
    private final int year;
    private final int topSpeed;

    public Bugatti(String model, int year, int topSpeed) {
        this.model = model;
        this.year = year;
        this.topSpeed = topSpeed;
    }

    @Override
    public void run() {
        int currentSpeed = 0;
        System.out.println("\nStarten van Bugatti " + model + " (" + year + ")...");

        while (currentSpeed < topSpeed) {
            try {
                Thread.sleep(200); // Wacht 0,2 seconde voor een vloeiende versnelling
                currentSpeed += 10; // Versnel met 10 km/u

                if (currentSpeed > topSpeed) {
                    currentSpeed = topSpeed;
                }

                // Print de snelheid live op één regel (net zoals je klok!)
                System.out.printf("\rSnelheid: %03d km/u", currentSpeed);

            } catch (InterruptedException e) {
                System.out.println("\nMotor gestopt (Thread interrupted)");
                return;
            }
        }

        System.out.println("\nTopsnelheid bereikt! (" + topSpeed + " km/u)");
    }
}
