import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private Employee dean;
    private List<Institute> institutes = new ArrayList<Institute>();

    public Faculty(String name) { this.name = name; }

    public void addInstitute(Institute i) { institutes.add(i); }

    public void setDean(Employee e) {
        this.dean = e;
        e.setLedFaculty(this);
    }

    public Employee getDean() { return dean; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Institute> getInstitutes() { return institutes; }
}
