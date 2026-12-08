import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class DeanAppointmentConsole {
    private final University university;

    public DeanAppointmentConsole(University university) {
        this.university = university;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in, StandardCharsets.UTF_8.name())) {
            new DeanAppointmentConsole(demoUniversity()).run(input, System.out);
        }
    }

    public void run(Scanner input, PrintStream output) {
        output.println("Университетская информационная система");
        output.println("UC-03 · Назначить декана");
        output.println("Факультеты: ФКН, Физический факультет");
        output.println("Кандидаты: E-101 — Анна Морозова, E-102 — Илья Орлов, E-103 — Мария Соколова");
        output.print("Название факультета: ");
        String facultyName = readLine(input);
        output.print("Код сотрудника: ");
        String employeeCode = readLine(input);

        Faculty faculty = university.findFaculty(facultyName);
        Employee employee = university.findEmployee(employeeCode);
        if (faculty == null || employee == null) {
            output.println("Назначение отклонено: факультет или сотрудник не найден.");
            return;
        }

        for (Faculty other : university.getFaculties()) {
            if (other != faculty && other.getDean() == employee) {
                output.println("Назначение отклонено: сотрудник уже возглавляет другой факультет.");
                return;
            }
        }

        Employee previousDean = faculty.getDean();
        faculty.appointDean(employee);
        output.printf("Факультет: %s%n", faculty.getName());
        output.printf("Предыдущий декан: %s%n", previousDean == null ? "не назначен" : previousDean.getName());
        output.printf("Назначен декан: %s%n", employee.getName());
    }

    private static String readLine(Scanner input) {
        return input.hasNextLine() ? input.nextLine().trim() : "";
    }

    private static University demoUniversity() {
        University university = new University();
        Faculty computerScience = new Faculty("ФКН");
        Faculty physics = new Faculty("Физический факультет");
        Institute computing = new Institute("Кафедра информатики", "Учебный корпус 1");
        Institute optics = new Institute("Кафедра оптики", "Учебный корпус 2");
        computerScience.addInstitute(computing);
        physics.addInstitute(optics);
        university.addFaculty(computerScience);
        university.addFaculty(physics);

        Employee anna = new AdministrativeEmployee("E-101", "Анна Морозова", "anna@example.org");
        ResearchAssociate ilya = new ResearchAssociate("E-102", "Илья Орлов", "ilya@example.org", "Компьютерные науки");
        ResearchAssociate maria = new ResearchAssociate("E-103", "Мария Соколова", "maria@example.org", "Оптика");
        ilya.assignInstitute(computing);
        maria.assignInstitute(optics);
        university.addEmployee(anna);
        university.addEmployee(ilya);
        university.addEmployee(maria);
        computerScience.appointDean(anna);
        physics.appointDean(maria);
        return university;
    }
}
