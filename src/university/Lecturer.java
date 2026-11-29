package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lecturer extends ResearchAssociate {

    private final List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public void teachCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.setLecturer(this);
        }
    }
}
