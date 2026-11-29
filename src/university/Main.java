package university;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Университетская информационная система ===");
        System.out.println();

        Faculty fkn = new Faculty("Факультет компьютерных наук");
        Faculty phil = new Faculty("Филологический факультет");

        Institute soft = new Institute("Кафедра программного обеспечения и информационных технологий",
                "ул. Кибернетики, 1");
        Institute math = new Institute("Кафедра математических методов", "ул. Кибернетики, 3");
        Institute lang = new Institute("Кафедра романо-германских языков", "ул. Филологическая, 7");
        fkn.addInstitute(soft);
        fkn.addInstitute(math);
        phil.addInstitute(lang);

        ResearchAssociate smirnova = new ResearchAssociate(1001, "Смирнова Анна", "smirnova@vsu.ru", "русская филология");
        ResearchAssociate ivanov = new ResearchAssociate(1002, "Иванов Сергей", "ivanov@vsu.ru", "базы данных");
        ResearchAssociate petrov = new ResearchAssociate(1003, "Петров Дмитрий", "petrov@vsu.ru", "машинное обучение");
        Lecturer sidorova = new Lecturer(1004, "Сидорова Елена", "sidorova@vsu.ru", "компиляторы");

        fkn.setDean(ivanov);
        phil.setDean(smirnova);

        ivanov.attachToInstitute(soft);
        sidorova.attachToInstitute(soft);
        petrov.attachToInstitute(math);

        System.out.println("-- Вовлечение научных сотрудников в проект --");
        Project ontology = new Project("Онтология ВГУ", LocalDate.of(2026, 2, 1), LocalDate.of(2026, 12, 31));
        System.out.println("Создан: " + ontology);
        ontology.start();
        System.out.println("ontology.start()  -> проект " + ontology.getStatus());

        List<Participation> participations = Arrays.asList(
                ivanov.participate(ontology, 12),
                petrov.participate(ontology, 8),
                sidorova.participate(ontology, 4));
        for (Participation p : participations) {
            System.out.println("  зарегистрировано участие: " + p);
        }
        System.out.println("Суммарная вовлечённость: " + ontology.getTotalHours() + " ч/нед");
        System.out.println();

        System.out.println("-- Учебные курсы --");
        Course java = new Course("Программирование на Java", 4.5f);
        Course compilers = new Course("Теория компиляторов", 3f);
        sidorova.teachCourse(java);
        sidorova.teachCourse(compilers);
        System.out.println("  " + java);
        System.out.println("  " + compilers);
        System.out.println();

        ontology.complete();
        System.out.println("ontology.complete() -> проект " + ontology.getStatus()
                + ", суммарно часов: " + ontology.getTotalHours());
        System.out.println();

        printReport(Arrays.asList(fkn, phil));

        courseLookup(Arrays.asList(java, compilers));
    }

    private static void printReport(List<Faculty> faculties) {
        System.out.println("=== Отчёт об университете ===");
        for (Faculty f : faculties) {
            System.out.println("  Факультет «" + f.getName() + "» — декан: " + f.getDean().getName());
            for (Institute i : f.getInstitutes()) {
                System.out.println("    " + i);
                List<ResearchAssociate> staff = i.getStaff();
                if (staff.isEmpty()) {
                    System.out.println("      (научных сотрудников нет)");
                }
                for (ResearchAssociate ra : staff) {
                    System.out.printf("      · %s, участие в проектах: %d%n",
                            ra.getName() + " — " + ra.getFieldOfStudy(), ra.getParticipations().size());
                }
            }
        }
        System.out.println("Общее число сотрудников: " + Employee.getCounter());
    }

    private static void courseLookup(List<Course> courses) {
        System.out.println();
        System.out.print("Введите номер курса для просмотра: ");
        Scanner in = new Scanner(System.in);
        try {
            int id = in.nextInt();
            Course found = null;
            for (Course c : courses) {
                if (c.getId() == id) {
                    found = c;
                }
            }
            System.out.println(found != null ? "  " + found : "  Курс с номером " + id + " не найден");
        } catch (InputMismatchException e) {
            System.out.println("  Ожидался номер курса (целое число).");
        } catch (NoSuchElementException e) {
            System.out.println("  (ввод недоступен — интерактивный режим пропущен)");
        }
    }
}
