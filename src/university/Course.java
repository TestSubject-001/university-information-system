package university;

public class Course {

    private static int nextId = 1;

    private final int id;
    private final String name;
    private final float hours;
    private Lecturer lecturer;

    public Course(String name, float hours) {
        this.id = nextId++;
        this.name = name;
        this.hours = hours;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getHours() {
        return hours;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }

    @Override
    public String toString() {
        String teacher = (lecturer != null) ? lecturer.getName() : "не назначен";
        return String.format("Курс №%d «%s» (%.1f ч/нед), преподаватель: %s", id, name, hours, teacher);
    }
}
