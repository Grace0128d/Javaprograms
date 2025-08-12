package javaprograms;

abstract class Vehicle {
    
    abstract void start();
    void stop() {
        System.out.println("Vehicle stopped.");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car is starting with a key...");
    }
}
class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike is starting with a kick...");
    }
}
public class Lab08 {
    public static void main(String[] args) {
        Vehicle myCar = new Car();
        Vehicle myBike = new Bike();

        System.out.println("Car:");
        myCar.start();   
        myCar.stop();   

        System.out.println("\nBike:");
        myBike.start();  
        myBike.stop();   
    }
}