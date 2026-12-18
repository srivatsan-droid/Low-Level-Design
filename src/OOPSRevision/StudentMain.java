package OOPSRevision;

class Student {
    String name;
    int rollNo;
    int marks;

    public void display() {
        System.out.println(name + " " + rollNo + " " + marks);
    }
}
public class StudentMain {
    public static void main(String[] args) {
        Student obj = new Student();
        obj.name = "Sri";
        obj.rollNo = 1234;
        obj.marks = 60;
        obj.display();
    }
}
