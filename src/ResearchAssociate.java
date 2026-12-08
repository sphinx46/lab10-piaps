import java.util.LinkedHashSet;
import java.util.Set;

public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private final Set<Institute> institutes = new LinkedHashSet<>();
    private final Set<Participation> participations = new LinkedHashSet<>();

    public ResearchAssociate(String socialSecurityNumber, String name, String email, String fieldOfStudy) {
        super(socialSecurityNumber, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    public void assignInstitute(Institute institute) {
        institutes.add(institute);
        institute.addResearcher(this);
    }

    public Institute[] getInstitutes() {
        return institutes.toArray(new Institute[0]);
    }

    public void addParticipation(Participation participation) {
        participations.add(participation);
    }

    public Participation[] getParticipations() {
        return participations.toArray(new Participation[0]);
    }
}
