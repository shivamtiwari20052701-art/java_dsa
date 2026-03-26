import java.util.*;

class Student {
    public int roll_no;
    public String name;
    public static String college;

    public static void read(){
        System.out.println("Read.....");
    }
    public void printStd(){
        System.out.println("Roll No: " +roll_no);
        System.out.println("Name: " +name);
        System.out.println("College: " +college);
    }
}
public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.roll_no = 1;
        s1.name = "Shyam";
        s1.college = "Arya";
        s1.read();
        s1.printStd();
    }
}