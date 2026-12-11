import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private List<Institute> institutes = new ArrayList<Institute>();
    private List<Participation> participations = new ArrayList<Participation>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getInfo() {
        return "Научный сотрудник: " + getName() + ", SSN " + getSsNo() + ", " + getEmail()
                + ", область: " + fieldOfStudy;
    }

    public void attachToInstitute(Institute i) {
        if (!institutes.contains(i)) {
            institutes.add(i);
            i.addResearcher(this);
        }
    }

    public Participation joinProject(Project p, int hours) {
        Participation part = new Participation(this, p, hours);
        participations.add(part);
        p.addParticipation(part);
        return part;
    }

    public List<Project> getProjects() {
        List<Project> result = new ArrayList<Project>();
        for (Participation part : participations) {
            result.add(part.getProject());
        }
        return result;
    }

    public String getFieldOfStudy() { return fieldOfStudy; }
    public void setFieldOfStudy(String fieldOfStudy) { this.fieldOfStudy = fieldOfStudy; }
    public List<Institute> getInstitutes() { return institutes; }
}
