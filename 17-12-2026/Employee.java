//Q3. Employee Payroll Management
class Employee {
    int empId;
    String name;
    double salary;

    static int nextId = 1001;
    static int count = 0;

    Employee(String n, double s) {
        empId = nextId++;
        name = n;
        salary = s;
        count++;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    static void displayCount() {
        System.out.println("Total Employees: " + count);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Amirtha", 25000);
        Employee e2 = new Employee("Priya", 30000);
        Employee e3 = new Employee("Divya", 28000);
        Employee e4 = new Employee("Kaviya", 35000);
        Employee e5 = new Employee("Anu", 32000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.displayCount();
    }
}
