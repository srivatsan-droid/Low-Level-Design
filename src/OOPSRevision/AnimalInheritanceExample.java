package OOPSRevision;

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}
class Dog1 extends Animal {
    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}
class cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}
public class AnimalInheritanceExample {
    public static void main(String[] args) {
        Animal a = new Dog1();
        a.sound();
        a = new cat();
        a.sound();
    }
}
