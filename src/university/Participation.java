package university;

public class Participation {

    private final int hours;
    private final ResearchAssociate associate;
    private final Project project;

    public Participation(ResearchAssociate associate, Project project, int hours) {
        this.associate = associate;
        this.project = project;
        this.hours = hours;
    }

    public int getHours() {
        return hours;
    }

    public ResearchAssociate getAssociate() {
        return associate;
    }

    public Project getProject() {
        return project;
    }

    @Override
    public String toString() {
        return String.format("%s -> «%s»: %d ч/нед", associate.getName(), project.getName(), hours);
    }
}
