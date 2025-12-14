// Interface
interface Vehicle {
    void changeGear(int gear);
    void applyBrakes(boolean brakes);
    void displaySpeed();
}

// Implementing class
class Car implements Vehicle {

    private int gear;
    private boolean brakesApplied;
    private int speed;

    public void changeGear(int gear) {
        this.gear = gear;
        speed = gear * 20; // base speed calculation
    }

    public void applyBrakes(boolean brakes) {
        this.brakesApplied = brakes;
        if (brakesApplied) {
            speed -= 10;
            if (speed < 0) {
                speed = 0;
            }
        }
    }

    public void displaySpeed() {
        System.out.println("Current Gear: " + gear);
        System.out.println("Brakes Applied: " + brakesApplied);
        System.out.println("Current Speed: " + speed + " km/h");
    }
}

// Main class
public class VehicleInterface {

    public static void main(String[] args) {

        Vehicle car = new Car();

        car.changeGear(3);
        car.applyBrakes(true);
        car.displaySpeed();
    }
}
