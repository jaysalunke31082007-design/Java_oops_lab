import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn;
    String name;
    Integer marks;
    Result result;

    Student(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;
    }

    void evaluate() {
        int m = marks;
        if (m == -1) {
            result = Result.ABSENT;
        } else if (m >= 40) {
            result = Result.PASS;
        } else {
            result = Result.FAIL;
        }
    }

    void display() {
        System.out.println("USN: " + usn + ", Name: " + name + ", Marks: " + marks + ", Result: " + result);
    }
}

public class ExamResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1));
            System.out.print("Enter USN: ");
            String usn = sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Marks (-1 for absent): ");
            int marks = sc.nextInt();
            sc.nextLine();
            students[i] = new Student(usn, name, marks);
            students[i].evaluate();
        }

        System.out.println("\nExamination Results");
        for (Student s : students) {
            s.display();
        }
        sc.close();
    }
}
