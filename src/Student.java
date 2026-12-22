public class Student {

    int registerNumber;
    String name;
    String department;
    String email;
    String phone;

    public Student(int registerNumber, String name,
                   String department, String email,
                   String phone) {

        this.registerNumber = registerNumber;
        this.name = name;
        this.department = department;
        this.email = email;
        this.phone = phone;
    }

    public void displayStudent() {

        System.out.println("Register Number: " + registerNumber);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("--------------------------------");
    }
}