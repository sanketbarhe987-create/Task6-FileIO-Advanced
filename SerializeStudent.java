import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerializeStudent {
    public static void main(String[] args) {
        try {
            Student s1 = new Student(101, "Amit", 89.5);

            FileOutputStream fos = new FileOutputStream("student.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(s1);

            oos.close();
            fos.close();

            System.out.println("Student object serialized successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}