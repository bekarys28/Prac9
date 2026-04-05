package Practice9.Composite;

// Компонент
abstract class OrganizationComponent {
    public void add(OrganizationComponent c) {}
    public abstract double getSalary();
    public abstract int getEmployeeCount();
    public abstract void show();
}

