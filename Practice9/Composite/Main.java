package Practice9.Composite;

// Client
public class Main {
    public static void main(String[] args) {
        Department it = new Department("IT");

        it.add(new Employee("Ali", 1000));
        it.add(new Employee("Dana", 1200));

        Department sub = new Department("QA");
        sub.add(new Employee("Test1", 800));

        it.add(sub);

        it.show();
        System.out.println("Total salary: " + it.getSalary());
        System.out.println("Total employees: " + it.getEmployeeCount());
    }
}