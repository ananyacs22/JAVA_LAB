import java.util.Scanner;

enum Result {
    PASS,
    FAIL,
    ABSENT
}

class Student {
    private String usn;
    private String name;
    private Integer marks;
    private Result resultStatus;

    public Student(String usn, String name, Integer marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;
        calculateResult();
    }

    private void calculateResult() {
        int rawMarks = this.marks;

        if (rawMarks == -1) {
            this.resultStatus = Result.ABSENT;
        } else if (rawMarks >= 40) {
            this.resultStatus = Result.PASS;
        } else {
            this.resultStatus = Result.FAIL;
        }
    }

    public void displayResult() {
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN           : " + this.usn);
        System.out.println("Name          : " + this.name);

        if (this.marks == -1) {
            System.out.println("Marks         : N/A (Absent)");
        } else {
            System.out.println("Marks         : " + this.marks);
        }

        System.out.println("Result Status : " + this.resultStatus);
        System.out.println("--------------------------");
    }
}

public class ExamResultSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student USN: ");
        String usn = scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Marks (0-100, or -1 if Absent): ");
        int inputMarks = scanner.nextInt();

        Integer boxedMarks = inputMarks;

        Student student = new Student(usn, name, boxedMarks);
        student.displayResult();
         System.out.println("ANANYA");
        System.out.println("1WA25CS033");


        scanner.close();
    }
}
