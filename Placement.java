
import java.util.*;

class Student {
    String USN, Name, Branch;
    double CGPA;

    Student(String USN, String Name, String Branch, double CGPA) {
        this.USN = USN;
        this.Name = Name;
        this.Branch = Branch;
        this.CGPA = CGPA;
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println("----------------------");
    }
}

public class Placement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Student Details");

            System.out.print("Enter USN: ");
            String usn = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Branch: ");
            String branch = sc.nextLine();

            System.out.print("Enter CGPA: ");
            double cgpa = sc.nextDouble();
            sc.nextLine();

            Student s = new Student(usn, name, branch, cgpa);

            list.add(s);
            map.put(usn, s);
        }

        System.out.println("\nAll Student Records");

        for (Student s : list) {
            s.display();
        }

        System.out.println("Enter USN to search: ");
        String searchUSN = sc.nextLine();

        if (map.containsKey(searchUSN)) {
            System.out.println("\nStudent Found");
            map.get(searchUSN).display();
        } else {
            System.out.println("Student not found");
        }

        sc.close();
    }
}
