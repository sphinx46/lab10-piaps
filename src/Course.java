import java.util.LinkedHashSet;
import java.util.Set;

public class Course {
    private final int id;
    private String name;
    private float weeklyDuration;
    private final Set<Lecturer> lecturers = new LinkedHashSet<>();

    public Course(int id, String name, float weeklyDuration) {
        this.id = id;
        this.name = name;
        this.weeklyDuration = weeklyDuration;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getWeeklyDuration() {
        return weeklyDuration;
    }

    public void rename(String name) {
        this.name = name;
    }

    public void setWeeklyDuration(float hours) {
        weeklyDuration = hours;
    }

    void addLecturer(Lecturer lecturer) {
        lecturers.add(lecturer);
    }

    public Lecturer[] getLecturers() {
        return lecturers.toArray(new Lecturer[0]);
    }
}
