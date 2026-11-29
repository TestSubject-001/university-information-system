package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Faculty {

    private final String name;
    private Employee dean;
    private final List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Employee getDean() {
        return dean;
    }

    public void setDean(Employee dean) {
        this.dean = dean;
    }

    public List<Institute> getInstitutes() {
        return Collections.unmodifiableList(institutes);
    }

    public void addInstitute(Institute institute) {
        institutes.add(institute);
    }
}
