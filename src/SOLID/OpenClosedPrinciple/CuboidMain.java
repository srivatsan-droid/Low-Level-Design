package SOLID.OpenClosedPrinciple;

class Cuboid {
    public double length;
    public double breadth;
    public double height;
}

// Application class to calculate total volume
class Application{

    // Calculates total volume of all cuboids
    public double getTotalVolume(Cuboid[] objects){
        double volumeSum = 0;

        // Iterate through each cuboid and calculate volume
        for (Cuboid obj : objects){
            volumeSum
                    += obj.length * obj.breadth * obj.height;
        }
        return volumeSum;
    }
}
public class CuboidMain {
    public static void main(String[] args) {
        Cuboid c1 = new Cuboid();
        c1.length = 5;
        c1.breadth = 10;
        c1.height = 15;

        // Creating second cuboid and setting dimensions
        Cuboid c2 = new Cuboid();
        c2.length = 2;
        c2.breadth = 4;
        c2.height = 6;

        // Storing cuboids in an array
        Cuboid[] cuboids = { c1, c2 };

        // Calculating and printing total volume
        Application app = new Application();
        System.out.println("Total Volume: "
                + app.getTotalVolume(cuboids));
    }
}
