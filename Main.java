
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {

        loadData();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search by Roll Number");
            System.out.println("4. Calculate Class Average");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Find Topper");
            System.out.println("8. Find Lowest Scorer");
            System.out.println("9. Search by Name");
            System.out.println("10. Sort by Marks");
            System.out.println("11. Sort by Roll Number");
            System.out.println("12. Total Student Count");
            System.out.println("13. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    calculateAverage();
                    break;

                case 5:
                    updateStudent();
                    break;

                case 6:
                    deleteStudent();
                    break;

                case 7:
                    findTopper();
                    break;

                case 8:
                    findLowestScorer();
                    break;

                case 9:
                    searchByName();
                    break;

                case 10:
                    sortByMarks();
                    break;

                case 11:
                    sortByRollNumber();
                    break;

                case 12:
                    System.out.println("Total Students: " + students.size());
                    break;

                case 13:
                    saveData();
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 13);

        sc.close();
    }

    // INPUT VALIDATION

    static int readInt(String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {
                return sc.nextInt();
            }

            System.out.println("Invalid input! Enter an integer.");
            sc.next();
        }
    }

    static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextDouble()) {
                return sc.nextDouble();
            }

            System.out.println("Invalid input! Enter a number.");
            sc.next();
        }
    }

    static String readName(String message) {

        while (true) {

            System.out.print(message);
            String name = sc.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println("Name cannot be empty.");
        }
    }

    static double readMarks() {

        while (true) {

            double marks = readDouble("Enter Marks: ");

            if (marks >= 0 && marks <= 100) {
                return marks;
            }

            System.out.println("Marks must be between 0 and 100.");
        }
    }

    // FIND STUDENT INDEX

    static int findStudentIndex(int roll) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).rollNumber == roll) {
                return i;
            }
        }

        return -1;
    }

    // ADD STUDENT

    static void addStudent() {

        int roll = readInt("Enter Roll Number: ");

        if (roll <= 0) {
            System.out.println("Roll Number must be positive.");
            return;
        }

        if (findStudentIndex(roll) != -1) {
            System.out.println("Roll Number already exists.");
            return;
        }

        sc.nextLine();

        String name = readName("Enter Name: ");
        double marks = readMarks();

        Student s = new Student(roll, name, marks);

        students.add(s);

        saveData();

        System.out.println("Student added successfully.");
    }

    // DISPLAY STUDENTS

    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (int i = 0; i < students.size(); i++) {
            students.get(i).displayDetails();
        }
    }

    // SEARCH BY ROLL NUMBER

    static void searchStudent() {

        int roll = readInt("Enter Roll Number to Search: ");

        int index = findStudentIndex(roll);

        if (index == -1) {
            System.out.println("Student not found.");
        }
        else {
            students.get(index).displayDetails();
        }
    }

    // CLASS AVERAGE

    static void calculateAverage() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        double total = 0;

        for (int i = 0; i < students.size(); i++) {
            total += students.get(i).marks;
        }

        double average = total / students.size();

        System.out.println("Class Average: " + average);
    }

    // UPDATE STUDENT

    static void updateStudent() {

        int roll = readInt("Enter Roll Number to Update: ");

        int index = findStudentIndex(roll);

        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        Student s = students.get(index);

        int newRoll = readInt("Enter New Roll Number: ");

        if (newRoll <= 0) {
            System.out.println("Roll Number must be positive.");
            return;
        }

        int duplicateIndex = findStudentIndex(newRoll);

        if (duplicateIndex != -1 && duplicateIndex != index) {
            System.out.println("Roll Number already exists.");
            return;
        }

        sc.nextLine();

        String newName = readName("Enter New Name: ");
        double newMarks = readMarks();

        s.rollNumber = newRoll;
        s.name = newName;
        s.marks = newMarks;

        saveData();

        System.out.println("Student updated successfully.");
    }

    // DELETE STUDENT

    static void deleteStudent() {

        int roll = readInt("Enter Roll Number to Delete: ");

        int index = findStudentIndex(roll);

        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Are you sure? Enter 1 for Yes, 0 for No: ");
        int confirm = readInt("");

        if (confirm == 1) {

            students.remove(index);
            saveData();

            System.out.println("Student deleted successfully.");
        }
        else {
            System.out.println("Delete cancelled.");
        }
    }

    // FIND TOPPER

    static void findTopper() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student topper = students.get(0);

        for (int i = 1; i < students.size(); i++) {

            if (students.get(i).marks > topper.marks) {
                topper = students.get(i);
            }
        }

        System.out.println("\n===== CLASS TOPPER =====");
        topper.displayDetails();
    }

    // FIND LOWEST SCORER

    static void findLowestScorer() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student lowest = students.get(0);

        for (int i = 1; i < students.size(); i++) {

            if (students.get(i).marks < lowest.marks) {
                lowest = students.get(i);
            }
        }

        System.out.println("\n===== LOWEST SCORER =====");
        lowest.displayDetails();
    }

    // SEARCH BY NAME

    static void searchByName() {

        sc.nextLine();

        String searchName = readName("Enter Student Name: ");

        boolean found = false;

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).name.equalsIgnoreCase(searchName)) {

                students.get(i).displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // SORT BY MARKS (HIGHEST TO LOWEST)

    static void sortByMarks() {

        for (int i = 0; i < students.size() - 1; i++) {

            for (int j = 0; j < students.size() - i - 1; j++) {

                if (students.get(j).marks < students.get(j + 1).marks) {

                    Student temp = students.get(j);

                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }

        System.out.println("Students sorted by marks.");
        displayStudents();
    }

    // SORT BY ROLL NUMBER

    static void sortByRollNumber() {

        for (int i = 0; i < students.size() - 1; i++) {

            for (int j = 0; j < students.size() - i - 1; j++) {

                if (students.get(j).rollNumber > students.get(j + 1).rollNumber) {

                    Student temp = students.get(j);

                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }

        System.out.println("Students sorted by roll number.");
        displayStudents();
    }

    // SAVE DATA TO FILE

    static void saveData() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (int i = 0; i < students.size(); i++) {

                Student s = students.get(i);

                writer.write(s.rollNumber + "," + s.name.replace(",", " ") + "," + s.marks);
                writer.newLine();
            }

        }
        catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // LOAD DATA FROM FILE

    static void loadData() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3) {

                    int roll = Integer.parseInt(data[0]);
                    String name = data[1];
                    double marks = Double.parseDouble(data[2]);

                    if (roll > 0 && marks >= 0 && marks <= 100
                            && findStudentIndex(roll) == -1) {

                        students.add(new Student(roll, name, marks));
                    }
                }
            }

            System.out.println("Student data loaded successfully.");

        }
        catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
