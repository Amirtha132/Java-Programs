//4.Student Result System
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor called");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;
    String department;

    Student(String name, int age, int rollNo, String department) {
        super(name, age);
        this.rollNo = rollNo;
        this.department = department;
        System.out.println("Student constructor called");
    }

    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int rollNo,
                    String department, double cgpa, String thesisTitle) {

        super(name, age, rollNo, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
        System.out.println("GraduateStudent constructor called");
    }

    String getResult() {
        if (cgpa >= 8.5) {
            return "Distinction";
        } else if (cgpa >= 7) {
            return "First Class";
        } else {
            return "Pass";
        }
    }

    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());
        System.out.println();
    }
}

public class GraduateStudentDemo {
    public static void main(String[] args) {

        GraduateStudent s1 = new GraduateStudent(
            "Amirtha", 20, 101, "IT", 9.2, "Artificial Intelligence"
        );

        GraduateStudent s2 = new GraduateStudent(
            "Priya", 21, 102, "CSE", 7.8, "Machine Learning"
        );

        GraduateStudent s3 = new GraduateStudent(
            "Kaviya", 22, 103, "ECE", 6.5, "IoT Applications"
        );

        System.out.println("\n--- Student 1 ---");
        s1.display();

        System.out.println("--- Student 2 ---");
        s2.display();

        System.out.println("--- Student 3 ---");
        s3.display();
    }
}
