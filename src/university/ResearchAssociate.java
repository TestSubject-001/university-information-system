package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ResearchAssociate extends Employee {

    private final String fieldOfStudy;
    private final List<Institute> institutes = new ArrayList<>();
    private final List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public List<Institute> getInstitutes() {
        return Collections.unmodifiableList(institutes);
    }

    public void attachToInstitute(Institute institute) {
        if (!institutes.contains(institute)) {
            institutes.add(institute);
            institute.addStaff(this);
        }
    }

    public List<Participation> getParticipations() {
        return Collections.unmodifiableList(participations);
    }

    public Participation participate(Project project, int hours) {
        Participation participation = new Participation(this, project, hours);
        participations.add(participation);
        project.addParticipation(participation);
        return participation;
    }
}
