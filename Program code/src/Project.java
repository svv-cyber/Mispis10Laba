import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Project {
    private String name;
    private Date start;
    private Date end;
    private List<Participation> participations = new ArrayList<Participation>();

    public Project(String name, Date start, Date end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public void addParticipation(Participation p) { participations.add(p); }

    public int getTotalHours() {
        int sum = 0;
        for (Participation p : participations) {
            sum += p.getHours();
        }
        return sum;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getStart() { return start; }
    public void setStart(Date start) { this.start = start; }
    public Date getEnd() { return end; }
    public void setEnd(Date end) { this.end = end; }
    public List<Participation> getParticipations() { return participations; }
}
