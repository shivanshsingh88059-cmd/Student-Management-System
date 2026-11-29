
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        int choice = 0;

        while (choice != 7) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Calculate Class Average");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                // 1. ADD STUDENT
                case 1:

                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();

                    boolean duplicate = false;

                    for (int i = 0; i < students.size(); i++) {

                        if (students.get(i).rollNumber == roll) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Roll Number already exists.");
                        break;
                    }

                    Student s = new Student();

                    s.rollNumber = roll;

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    s.name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks! Enter marks between 0 and 100.");
                        break;
                    }

                    s.marks = marks;

                    students.add(s);

                    System.out.println("Student added successfully.");

                    break;


                // 2. DISPLAY ALL STUDENTS
                case 2:

                    if (students.size() == 0) {
                        System.out.println("No students available.");
                    }
                    else {

                        for (int i = 0; i < students.size(); i++) {
                            students.get(i).displayDetails();
                        }
                    }

                    break;


                // 3. SEARCH STUDENT
                case 3:

                    if (students.size() == 0) {
                        System.out.println("No students available.");
                    }
                    else {

                        System.out.print("Enter Roll Number to Search: ");
                        int searchRoll = sc.nextInt();

                        boolean found = false;

                        for (int i = 0; i < students.size(); i++) {

                            if (students.get(i).rollNumber == searchRoll) {

                                students.get(i).displayDetails();
                                found = true;
                                break;
                            }
                        }

                        if (found == false) {
                            System.out.println("Student not found.");
                        }
                    }

                    break;


                // 4. CALCULATE CLASS AVERAGE
                case 4:

                    if (students.size() == 0) {
                        System.out.println("No students available.");
                    }
                    else {

                        double totalMarks = 0;

                        for (int i = 0; i < students.size(); i++) {
                            totalMarks = totalMarks + students.get(i).marks;
                        }

                        double average = totalMarks / students.size();

                        System.out.println("Class Average: " + average);
                    }

                    break;


                // 5. UPDATE STUDENT
                case 5:

                    if (students.size() == 0) {
                        System.out.println("No students available.");
                    }
                    else {

                        System.out.print("Enter Roll Number to Update: ");
                        int updateRoll = sc.nextInt();

                        boolean foundUpdate = false;

                        for (int i = 0; i < students.size(); i++) {

                            if (students.get(i).rollNumber == updateRoll) {

                                System.out.print("Enter New Roll Number: ");
                                int newRoll = sc.nextInt();

                                boolean duplicateUpdate = false;

                                for (int j = 0; j < students.size(); j++) {

                                    if (students.get(j).rollNumber == newRoll && j != i) {
                                        duplicateUpdate = true;
                                        break;
                                    }
                                }

                                if (duplicateUpdate) {
                                    System.out.println("This Roll Number already exists.");
                                    break;
                                }

                                sc.nextLine();

                                System.out.print("Enter New Name: ");
                                String newName = sc.nextLine();

                                System.out.print("Enter New Marks: ");
                                double newMarks = sc.nextDouble();

                                if (newMarks < 0 || newMarks > 100) {
                                    System.out.println("Invalid marks! Enter marks between 0 and 100.");
                                    break;
                                }

                                students.get(i).rollNumber = newRoll;
                                students.get(i).name = newName;
                                students.get(i).marks = newMarks;

                                System.out.println("Student updated successfully.");

                                foundUpdate = true;
                                break;
                            }
                        }

                        if (foundUpdate == false) {
                            System.out.println("Student not found or update cancelled.");
                        }
                    }

                    break;


                // 6. DELETE STUDENT
                case 6:

                    if (students.size() == 0) {
                        System.out.println("No students available.");
                    }
                    else {

                        System.out.print("Enter Roll Number to Delete: ");
                        int deleteRoll = sc.nextInt();

                        boolean foundDelete = false;

                        for (int i = 0; i < students.size(); i++) {

                            if (students.get(i).rollNumber == deleteRoll) {

                                System.out.print("Are you sure? Enter 1 for Yes, 0 for No: ");
                                int confirm = sc.nextInt();

                                if (confirm == 1) {

                                    students.remove(i);
                                    System.out.println("Student deleted successfully.");
                                }
                                else {
                                    System.out.println("Delete cancelled.");
                                }

                                foundDelete = true;
                                break;
                            }
                        }

                        if (foundDelete == false) {
                            System.out.println("Student not found.");
                        }
                    }

                    break;


                // 7. EXIT
                case 7:


                    System.out.println("Thank you !");
                    break;


                default:

                    System.out.println("Invalid Choice.");
            }
        }

        sc.close();
    }
}
