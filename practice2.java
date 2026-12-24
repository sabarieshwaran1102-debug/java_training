package day13a;



class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike starts with a kick");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}

class Bus extends Vehicle {
    @Override
    void start() {
        System.out.println("Bus starts with a button");
    }
}

public class practice2 {
    public static void main(String[] args) {

        Vehicle v1 = new Bike();
        Vehicle v2 = new Car();
        Vehicle v3 = new Bus();

        v1.start();
        v2.start();
        v3.start();
    }
}
