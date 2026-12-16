//6.University Hierarchy

class Institution implements AutoCloseable {
    String name, location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution object created");
    }

    void display() {
        System.out.println("Institution Name: " + name);
        System.out.println("Location: " + location);
    }

    public void close() {
        System.out.println("Institution object cleaned up");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location, String university, int departments) {
        super(name, location);
        this.university = university;
        this.departments = departments;
        System.out.println("College object created");
    }

    void display() {
        super.display();
        System.out.println("University: " + university);
        System.out.println("Departments: " + departments);
    }

    public void close() {
        System.out.println("College object cleaned up");
        super.close();
    }
}

class Department extends College {
    String deptName, hod;

    Department(String name, String location, String university,
               int departments, String deptName, String hod) {

        super(name, location, university, departments);
        this.deptName = deptName;
        this.hod = hod;
        System.out.println("Department object created");
    }

    void display() {
        super.display();
        System.out.println("Department: " + deptName);
        System.out.println("HOD: " + hod);
    }

    public void close() {
        System.out.println("Department object cleaned up");
        super.close();
    }
}

public class UniversityHierarchy {
    public static void main(String[] args) {

        try (Department d = new Department(
            "HICET", "Coimbatore", "Anna University",
            10, "Information Technology", "Dr. Kumar")) {

            System.out.println("\n--- Department Details ---");
            d.display();
        }
    }
}
