import java.util.ArrayList;
import java.util.Collection;

public class University {
    private final Collection<Faculty> faculties = new ArrayList<>();
    private final Collection<Employee> employees = new ArrayList<>();

    public int getEmployeeCount() {
        return employees.size();
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Faculty[] getFaculties() {
        return faculties.toArray(new Faculty[0]);
    }

    public Faculty findFaculty(String name) {
        return faculties.stream()
                .filter(faculty -> faculty.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public Employee findEmployee(String code) {
        return employees.stream()
                .filter(employee -> employee.getSocialSecurityNumber().equalsIgnoreCase(code))
                .findFirst()
                .orElse(null);
    }
}
