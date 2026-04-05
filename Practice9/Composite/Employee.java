package Practice9.Composite;

// Employee
class Employee extends OrganizationComponent {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public int getEmployeeCount() {
        return 1;
    }

    public void show() {
        System.out.println("Employee: " + name + " Salary: " + salary);
    }
}
