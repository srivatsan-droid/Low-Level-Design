package OOPSRevision;

class Dog {
    String name;
    int age;
    void bark() {
        System.out.println(name + " says Woof!");
    }
}
public class MainClass {
    public static void main(String[] args) {
        Dog obj = new Dog();
        obj.name = "Bruno";
        obj.age = 2;

        Dog obj1 = new Dog();
        obj.name = "Tommy";
        obj.age = 5;

        System.out.println(obj.name + " " + obj.age + " " + obj1.age + " " + obj1.name);
    }
}
