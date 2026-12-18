package OOPSRevision;

class Student1 {
    private int age;
    int getAge() {
        return age;
    }
    public void SetAge(int age) {
        if(age < 18) {
            System.out.println("He/She is not eligible to Vote");
        }
        else {
            System.out.println("Valid to Vote");
        }
    }
}
public class EncapsulateMain {
    public static void main(String[] args) {
        Student1 s = new Student1();
        s.SetAge(18);
        System.out.println("Age: " + s.getAge());

        // Attempt to set invalid age
        s.SetAge(-5);
        System.out.println("Age : " + s.getAge());
    }
}
