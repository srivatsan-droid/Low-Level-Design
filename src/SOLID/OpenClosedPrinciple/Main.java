package SOLID.OpenClosedPrinciple;
abstract class GeoObject {
    public abstract double getVolume();
}
class Cuboid1 extends GeoObject {
    public double length;
    public double breadth;
    public double height;
    @Override
    public double getVolume() {
        return length * breadth * height;
    }
}
class Sphere extends GeoObject{
    public double radius;

    @Override
    public double getVolume(){
        return (4.0 / 3) * Math.PI * radius * radius * radius;
    }
}
class Application1{

    public double getTotalVolume(GeoObject[] objects){
        double volumeSum = 0;

        for (GeoObject obj : objects){
            volumeSum += obj.getVolume();
        }
        return volumeSum;
    }
}
public class Main {
    public static void main(String[] args) {
        GeoObject[] objects = new GeoObject[]{
                new Cuboid1(){{
                    length = 5; breadth = 10; height = 15;
                }},
                new Sphere(){{
                    radius = 5;
                }}
        };

        Application1 app = new Application1();
        System.out.println("Total Volume: " + app.getTotalVolume(objects));
    }
}
