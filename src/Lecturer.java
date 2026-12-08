import java.util.LinkedHashSet;
import java.util.Set;

public class Lecturer extends ResearchAssociate {
    private final Set<Course> courses = new LinkedHashSet<>();

    public Lecturer(String socialSecurityNumber, String name, String email, String fieldOfStudy) {
        super(socialSecurityNumber, name, email, fieldOfStudy);
    }

    public void assignCourse(Course course) {
        courses.add(course);
        course.addLecturer(this);
    }

    public Course[] getCourses() {
        return courses.toArray(new Course[0]);
    }
}
