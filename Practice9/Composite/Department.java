package Practice9.Composite;

import java.util.ArrayList;
import java.util.List;

// Department
class Department extends OrganizationComponent {
    private String name;
    private List<OrganizationComponent> list = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public void add(OrganizationComponent c) {
        list.add(c);
    }

    public double getSalary() {
        return list.stream().mapToDouble(OrganizationComponent::getSalary).sum();
    }

    public int getEmployeeCount() {
        return list.stream().mapToInt(OrganizationComponent::getEmployeeCount).sum();
    }

    public void show() {
        System.out.println("Department: " + name);
        for (OrganizationComponent c : list) {
            c.show();
        }
    }
}
