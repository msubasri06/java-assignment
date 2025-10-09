// Base class
class Vehicle {
    protected int speed; // current speed

    Vehicle() {
        speed = 0; // default speed
    }

    // Method to be overridden
    void speedUp() {
        speed += 5; // generic speed increase
        System.out.println("Vehicle speeds up. Current speed: " + speed + " km/h");
    }
}

// Subclass Car
class Car extends Vehicle {
    @Override
    void speedUp() {
        speed += 20; // cars speed up faster
        System.out.println("Car speeds up. Current speed: " + speed + " km/h");
    }
}

// Subclass Bicycle
class Bicycle extends Vehicle {
    @Override
    void speedUp() {
        speed += 2; // bicycles speed up slower
        System.out.println("Bicycle speeds up. Current speed: " + speed + " km/h");
    }
}

// Main class
public class pro{
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bicycle = new Bicycle();

        // Speed up both vehicles
        car.speedUp();
        car.speedUp();

        bicycle.speedUp();
        bicycle.speedUp();
    }
}

