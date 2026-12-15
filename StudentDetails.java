import java.util.Scanner;

class Student {
    String usn;
    String name;

    void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + usn + ", Name: " + name);
    }
}

public class StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1));
            students[i] = new Student();
            students[i].accept(sc);
        }
        System.out.println("\nStudent Details");
        for (Student s : students) {
            s.display();
        }
        sc.close();
    }
}
