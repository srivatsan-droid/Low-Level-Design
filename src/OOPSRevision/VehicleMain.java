package OOPSRevision;
abstract class vehicle {
    abstract void start();

    void stop() {
        System.out.println("Vehicle Stopped");
    }
}
class car extends vehicle {
    @Override
    public void start() {
        System.out.println("Car has started");
    }
}
public class VehicleMain {
    public static void main(String[] args) {
        vehicle vehicle = new car();
        vehicle.start();
        vehicle.stop();
    }
}
