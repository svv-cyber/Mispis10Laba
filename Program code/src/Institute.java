import java.util.ArrayList;
import java.util.List;

public class Institute {
    private String name;
    private String address;
    private List<ResearchAssociate> researchers = new ArrayList<ResearchAssociate>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void addResearcher(ResearchAssociate r) {
        if (!researchers.contains(r)) {
            researchers.add(r);
            r.attachToInstitute(this);
        }
    }

    public List<ResearchAssociate> getResearchers() { return researchers; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
