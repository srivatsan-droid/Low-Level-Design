package OOPSRevision;

class Vehicle1 {
    void start() {
        System.out.println("vehicle Starts");
    }
}
class Car extends Vehicle1 {
    void drive() {
        System.out.println("Driving Car");
    }
}
public class SingleInheritanceMain {
    public static void main(String[] args) {
        Car obj = new Car();
        obj.drive();;
        obj.start();
    }
}
