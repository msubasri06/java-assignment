// Abstract class
abstract class Animal {
    // Abstract method (no body)
    abstract void sound();
}

// Subclass Lion
class Lion extends Animal {
    // Implement abstract method
    @Override
    void sound() {
        System.out.println("Lion roars: Roarrr!");
    }
}

// Subclass Tiger
class Tiger extends Animal {
    // Implement abstract method
    @Override
    void sound() {
        System.out.println("Tiger growls: Grrr!");
    }
}

// Main class
public class proj {
    public static void main(String[] args) {
        // Create objects of Lion and Tiger
        Animal lion = new Lion();
        Animal tiger = new Tiger();

        // Call their sound() methods
        lion.sound();
        tiger.sound();
    }
}
