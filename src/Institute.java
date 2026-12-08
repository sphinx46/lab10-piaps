import java.util.LinkedHashSet;
import java.util.Set;

public class Institute {
    private String name;
    private String address;
    private final Set<ResearchAssociate> researchers = new LinkedHashSet<>();

    public Institute(String name, String address) {
        updateDetails(name, address);
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void updateDetails(String name, String address) {
        this.name = name;
        this.address = address;
    }

    void addResearcher(ResearchAssociate researcher) {
        researchers.add(researcher);
    }

    public ResearchAssociate[] getResearchers() {
        return researchers.toArray(new ResearchAssociate[0]);
    }
}
