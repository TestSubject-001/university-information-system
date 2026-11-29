package university;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Project {

    public enum Status {
        PLANNED("Планируется"),
        ACTIVE("Активен"),
        COMPLETED("Завершён");

        private final String label;

        Status(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private final String name;
    private final LocalDate start;
    private final LocalDate end;
    private Status status = Status.PLANNED;
    private final List<Participation> participations = new ArrayList<>();

    public Project(String name, LocalDate start, LocalDate end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getName() {
        return name;
    }

    public LocalDate getStart() {
        return start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public Status getStatus() {
        return status;
    }

    public void start() {
        if (status != Status.PLANNED) {
            throw new IllegalStateException("Переход start() возможен только из состояния «Планируется»");
        }
        status = Status.ACTIVE;
    }

    public void complete() {
        if (status != Status.ACTIVE) {
            throw new IllegalStateException("Переход complete() возможен только из состояния «Активен»");
        }
        status = Status.COMPLETED;
    }

    public List<Participation> getParticipations() {
        return Collections.unmodifiableList(participations);
    }

    void addParticipation(Participation participation) {
        if (status != Status.ACTIVE) {
            throw new IllegalStateException("Вовлечение в проект возможно только в состоянии «Активен»");
        }
        participations.add(participation);
    }

    public int getTotalHours() {
        int total = 0;
        for (Participation p : participations) {
            total += p.getHours();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("Проект «%s» (%s … %s), статус: %s", name, start, end, status);
    }
}
