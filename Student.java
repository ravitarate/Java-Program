import java.util.*;

public class Student {
    String name;
    int rollno;

    Student(String n, int r) {
        name = n;
        rollno = r;
        System.out.println(" New Studentregisteration " + name + " Roll no" + rollno);

    }

    void display() {
        System.out.println("name: " + name);
        System.out.println(" roll no :" + rollno);

    }



public static void main(String[] args) {

    Student s1 = new Student("Ravi", 101);
    Student s2 = new Student("Amit", 102);
    s1.display();
    s2.display();

}
}