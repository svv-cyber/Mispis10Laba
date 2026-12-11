import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    private List<Course> courses = new ArrayList<Course>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public String getInfo() {
        return "Преподаватель: " + getName() + ", SSN " + getSsNo() + ", " + getEmail()
                + ", область: " + getFieldOfStudy();
    }

    public void assignCourse(Course c) {
        if (!courses.contains(c)) {
            courses.add(c);
            c.addLecturer(this);
        }
    }

    public List<Course> getCourses() { return courses; }
}
