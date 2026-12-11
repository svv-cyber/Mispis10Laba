public class Participation {
    private int hours;
    private ResearchAssociate associate;
    private Project project;

    public Participation(ResearchAssociate associate, Project project, int hours) {
        this.associate = associate;
        this.project = project;
        this.hours = hours;
    }

    public ResearchAssociate getAssociate() { return associate; }
    public Project getProject() { return project; }
    public int getHours() { return hours; }
    public void setHours(int hours) { this.hours = hours; }
}
