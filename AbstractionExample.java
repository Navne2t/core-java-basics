// Abstraction = hiding implementation details and showing only essential features.
// Done using abstract classes or interfaces.

abstract class Vehicle{
    abstract void start();
    void stop(){
        System.out.println("Vehicle Stops");
    }
}
class Car extends Vehicle{
    void start(){
        System.out.println("Car Stats after key inserted");
    }
}
public class AbstractionExample {
    public static void main(String agrs[]){
        Vehicle c1 = new Car();
        c1.start();
        c1.stop();

        Car c2 = new Car();
        c2.start();
        c2.stop();
    }
}
