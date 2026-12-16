//8.Hospital Staff Management
import java.util.*;
class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patients;

    Doctor(int id, String name, double salary,
           String specialization, double consultationFee, int patients) {

        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patients = patients;
    }

    double calculatePay() {
        return salary + (consultationFee * patients);
    }

    void display() {
        System.out.println("\nDoctor");
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Patients Seen: " + patients);
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {

        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 3000;
        }
        return salary;
    }

    void display() {
        System.out.println("\nNurse");
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String labName, int certifications) {

        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + (certifications * 1000);
    }

    void display() {
        System.out.println("\nTechnician");
        super.display();
        System.out.println("Lab Name: " + labName);
        System.out.println("Certifications: " + certifications);
    }
}

public class HospitalStaff {
    public static void main(String[] args) {

        ArrayList<Staff> staffList = new ArrayList<>();

        staffList.add(new Doctor(
            101, "Arun", 50000, "Cardiology", 500, 20
        ));

        staffList.add(new Nurse(
            102, "Priya", 25000, "Night", 5
        ));

        staffList.add(new Technician(
            103, "Kumar", 30000, "Blood Lab", 3
        ));

        System.out.println("HOSPITAL PAYROLL REPORT");

        for (Staff s : staffList) {
            s.display();
        }
    }
}
