import java.util.ArrayList;
import java.util.List;

public class Course {
    private int id;
    private String name;
    private float hours;
    private List<Lecturer> lecturers = new ArrayList<Lecturer>();

    public Course(int id, String name, float hours) {
        this.id = id;
        this.name = name;
        this.hours = hours;
    }

    public String getInfo() {
        return "Курс #" + id + ": " + name + ", часов в неделю: " + hours;
    }

    public void addLecturer(Lecturer l) {
        if (!lecturers.contains(l)) {
            lecturers.add(l);
            l.assignCourse(this);
        }
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public float getHours() { return hours; }
    public void setHours(float hours) { this.hours = hours; }
    public List<Lecturer> getLecturers() { return lecturers; }
}
