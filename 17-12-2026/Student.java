//Q1. University Student Registration System
class Student {
    int studentId;
    String name;
    static int count = 0;

    Student(int id, String n) {
        studentId = id;
        name = n;
        count++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
    }

    static void displayCount() {
        System.out.println("Total Registrations: " + count);
    }

    public static void main(String[] args) {
        Student s1 = new Student(101, "Amirtha");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Divya");
        Student s4 = new Student(104, "Kaviya");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.displayCount();
    }
}
