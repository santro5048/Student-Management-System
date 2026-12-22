import java.util.Scanner;
import java.util.ArrayList;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Total Students");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
    System.out.println("\n--- ADD STUDENT ---");

    System.out.print("Enter Register Number: ");
    int regNo = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Student Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Department: ");
    String department = sc.nextLine();

    System.out.print("Enter Email: ");
    String email = sc.nextLine();

    System.out.print("Enter Phone Number: ");
    String phone = sc.nextLine();

    Student s = new Student(regNo, name, department, email, phone);

    students.add(s);

    System.out.println("\nStudent added successfully!");

    break;

                case 2:
    System.out.println("\n--- ALL STUDENTS ---");

    if (students.isEmpty()) {
        System.out.println("No students found.");
    } else {
        for (Student student : students) {
            student.displayStudent();
        }
    }

    break;
                
                case 3:
    System.out.println("\n--- SEARCH STUDENT ---");

    System.out.print("Enter Register Number: ");
    int searchReg = sc.nextInt();

    boolean found = false;

    for (Student student : students) {
        if (student.registerNumber == searchReg) {
            student.displayStudent();
            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student not found!");
    }

    break;

                case 4:
    System.out.println("\n--- UPDATE STUDENT ---");

    System.out.print("Enter Register Number: ");
    int updateReg = sc.nextInt();
    sc.nextLine();

    boolean updated = false;

    for (Student student : students) {

        if (student.registerNumber == updateReg) {

            System.out.print("Enter New Name: ");
            student.name = sc.nextLine();

            System.out.print("Enter New Department: ");
            student.department = sc.nextLine();

            System.out.print("Enter New Email: ");
            student.email = sc.nextLine();

            System.out.print("Enter New Phone: ");
            student.phone = sc.nextLine();

            System.out.println("Student updated successfully!");

            updated = true;
            break;
        }
    }

    if (!updated) {
        System.out.println("Student not found!");
    }

    break;
                
                case 5:
    System.out.println("\n--- DELETE STUDENT ---");

    System.out.print("Enter Register Number: ");
    int deleteReg = sc.nextInt();

    boolean deleted = false;

    for (int i = 0; i < students.size(); i++) {

        if (students.get(i).registerNumber == deleteReg) {

            students.remove(i);

            System.out.println("Student deleted successfully!");

            deleted = true;
            break;
        }
    }

    if (!deleted) {
        System.out.println("Student not found!");
    }

    break;

                case 6:
    System.out.println("\n--- TOTAL STUDENTS ---");

    System.out.println("Total Registered Students: " + students.size());

    break;

                case 7:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}