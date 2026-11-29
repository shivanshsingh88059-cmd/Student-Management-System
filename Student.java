
public class Student {

    int rollNumber;
    String name;
    double marks;

    void displayDetails() {

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);

        if (marks >= 90) {
            System.out.println("Grade: A+");
        }
        else if (marks >= 80) {
            System.out.println("Grade: A");
        }
        else if (marks >= 70) {
            System.out.println("Grade: B");
        }
        else if (marks >= 60) {
            System.out.println("Grade: C");
        }
        else {
            System.out.println("Grade: Needs Improvement");
        }

        System.out.println("----------------------");
    }
}
