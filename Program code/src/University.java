import java.util.ArrayList;
import java.util.List;

public class University {
    private List<Faculty> faculties = new ArrayList<Faculty>();

    public void addFaculty(Faculty f) { faculties.add(f); }
    public List<Faculty> getFaculties() { return faculties; }
    public int getEmployeeCount() { return Employee.getCounter(); }
}
