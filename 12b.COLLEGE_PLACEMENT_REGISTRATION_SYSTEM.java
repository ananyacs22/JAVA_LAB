import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    private String usn;
    private String name;
    private String branch;
    private double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String getUsn() {
        return usn;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public double getCgpa() {
        return cgpa;
    }

    @Override
    public String toString() {
        return String.format("USN: %-12s | Name: %-18s | Branch: %-8s | CGPA: %.2f", usn, name, branch, cgpa);
    }
}

public class CollegePlacementSystem {
    private ArrayList<Student> studentList;
    private HashMap<String, Student> studentMap;

    public CollegePlacementSystem() {
        this.studentList = new ArrayList<>();
        this.studentMap = new HashMap<>();
    }

    public void registerStudent(String usn, String name, String branch, double cgpa) {
        String normalizedUsn = usn.trim().toUpperCase();
        if (studentMap.containsKey(normalizedUsn)) {
            System.out.println("Error: Student with USN '" + normalizedUsn + "' is already registered.");
            return;
        }
        if (cgpa < 0.0 || cgpa > 10.0) {
            System.out.println("Error: CGPA must be between 0.0 and 10.0.");
            return;
        }
        Student student = new Student(normalizedUsn, name.trim(), branch.trim().toUpperCase(), cgpa);
        studentList.add(student);
        studentMap.put(normalizedUsn, student);
        System.out.println("Success: Registered student '" + student.getName() + "' (" + normalizedUsn + ").");
    }

    public void searchByUsn(String usn) {
        String normalizedUsn = usn.trim().toUpperCase();
        Student student = studentMap.get(normalizedUsn);
        if (student != null) {
            System.out.println("Found: " + student);
        } else {
            System.out.println("Not Found: No student registered with USN '" + normalizedUsn + "'.");
        }
    }

    public void removeRecord(String usn) {
        String normalizedUsn = usn.trim().toUpperCase();
        Student removedStudent = studentMap.remove(normalizedUsn);
        if (removedStudent != null) {
            studentList.remove(removedStudent);
            System.out.println("Success: Removed placement record for '" + removedStudent.getName() + "' (" + normalizedUsn + ").");
        } else {
            System.out.println("Not Found: No student registered with USN '" + normalizedUsn + "'.");
        }
    }

    public void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students are currently registered for placement.");
            return;
        }
        System.out.println("\n--- Registered Students for Placement (" + studentList.size() + ") ---");
        Iterator<Student> iterator = studentList.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println("-----------------------------------------------------------");
    }

    public static void main(String[] args) {
        CollegePlacementSystem system = new CollegePlacementSystem();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== College Placement Registration System ===");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record");
            System.out.println("4. Display All Registered Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Branch: ");
                    String branch = scanner.nextLine();
                    System.out.print("Enter CGPA: ");
                    if (scanner.hasNextDouble()) {
                        double cgpa = scanner.nextDouble();
                        scanner.nextLine();
                        system.registerStudent(usn, name, branch, cgpa);
                    } else {
                        System.out.println("Invalid CGPA format.");
                        scanner.nextLine();
                    }
                    break;
                case 2:
                    System.out.print("Enter USN to search: ");
                    system.searchByUsn(scanner.nextLine());
                    break;
                case 3:
                    System.out.print("Enter USN to remove: ");
                    system.removeRecord(scanner.nextLine());
                    break;
                case 4:
                    system.displayAllStudents();
                    break;
                case 5:
                    System.out.println("Exiting College Placement Registration System. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select an option from 1 to 5.");
            }
        }
    }
  System.out.println("ANANYA");
 System.out.println("1WA25CS033");}
