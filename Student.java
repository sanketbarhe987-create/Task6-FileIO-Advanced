import java.io.Serializable;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    int rollNo;
    String name;
    double marks;

    public Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name   : " + name);
        System.out.println("Marks  : " + marks);
    }
}