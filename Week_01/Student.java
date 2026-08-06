import java.util.Scanner;

public class Student {
    private String name;
    private double test1;
    private double test2;

    // Constructor
    public Student(String name) {
        this.name = name;
    }

    // printName
    public void printName() {
        System.out.println(name);
    }

    // getName
    public String getName() {
        return name;
    }

    // inputGrades with validation
    public void inputGrades() {
        Scanner sc = new Scanner(System.in);

        // Test 1
        while (true) {
            System.out.print("Enter Test 1 marks: ");
            test1 = sc.nextDouble();
            System.out.print("Enter Test 2 marks: ");
            test2 = sc.nextDouble();
            if ((test1 >= 0 && test1 <= 100) && (test2 >= 0 && test2 <= 100)) break;
            System.out.println("Invalid! Enter between 0-100.");
        }
    }

    // getAverage
    public double getAverage() {
        return (test1 + test2) / 2;
    }

    // toString
    public String toString() {
        return "Name: " + name + ", Test1: " + test1 + ", Test2: " + test2;
    }
}