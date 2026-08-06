public class Grades {
    public static void main(String[] args) {

        // Creating objects
        Student s1 = new Student("Ali");
        Student s2 = new Student("Sara");

        // Input grades
        System.out.println("Enter marks for Student 1:");
        s1.inputGrades();

        System.out.println("\nEnter marks for Student 2:");
        s2.inputGrades();

        // Display averages
        System.out.println("\nAverages:");
        System.out.println(s1.getName() + " average: " + s1.getAverage());
        System.out.println(s2.getName() + " average: " + s2.getAverage());

        // Printing objects (toString automatically called)
        System.out.println("\nDetails:");
        System.out.println(s1);
        System.out.println(s2);
    }
}