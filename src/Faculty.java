import java.util.ArrayList;
import java.util.Collection;

public class Faculty {
    private String name;
    private Employee dean;
    private final Collection<Institute> institutes = new ArrayList<>();

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Employee getDean() {
        return dean;
    }

    public void rename(String name) {
        this.name = name;
    }

    public void addInstitute(Institute institute) {
        institutes.add(institute);
    }

    public void appointDean(Employee employee) {
        dean = employee;
    }

    public Institute[] getInstitutes() {
        return institutes.toArray(new Institute[0]);
    }
}
