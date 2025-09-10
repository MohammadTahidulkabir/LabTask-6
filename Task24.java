class Vehicle {
    String defineMe() {
        return "a vehicle with pedals";
    }
}

class Cycle extends Vehicle {
    String defineMe() {
        return "a cycle who is " + super.defineMe();
    }
}

class Motorcycle extends Cycle {
    @Override
    String defineMe() {
        return "a motorcycle, I am a cycle with an engine.";
    }

    void printDescription() {
        System.out.println("Hello I am " + defineMe());
        System.out.println("My ancestor is " + super.defineMe() + ".");
    }
}

public class Task24 {
    public static void main(String[] args) {
        Motorcycle moto = new Motorcycle();
        moto.printDescription();
    }
}
