import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final SimpleDateFormat fmt = new SimpleDateFormat("dd.MM.yyyy");

    private static University uni = new University();
    private static List<Employee> employees = new ArrayList<Employee>();
    private static List<Project> projects = new ArrayList<Project>();
    private static List<Course> courses = new ArrayList<Course>();

    public static void main(String[] args) {
        while (true) {
            System.out.println();
            System.out.println("=== Университетская информационная система ===");
            System.out.println("1  Добавить факультет");
            System.out.println("2  Добавить кафедру в факультет");
            System.out.println("3  Добавить сотрудника");
            System.out.println("4  Назначить декана");
            System.out.println("5  Прикрепить научного сотрудника к кафедре");
            System.out.println("6  Создать проект");
            System.out.println("7  Назначить научного сотрудника на проект");
            System.out.println("8  Создать курс");
            System.out.println("9  Назначить курс преподавателю");
            System.out.println("10 Показать всё");
            System.out.println("0  Выход");
            int cmd = readInt("Выбор: ");
            switch (cmd) {
                case 1: addFaculty(); break;
                case 2: addInstitute(); break;
                case 3: addEmployee(); break;
                case 4: assignDean(); break;
                case 5: attach(); break;
                case 6: createProject(); break;
                case 7: joinProject(); break;
                case 8: createCourse(); break;
                case 9: assignCourse(); break;
                case 10: showAll(); break;
                case 0: return;
                default: System.out.println("Нет такого пункта.");
            }
        }
    }

    private static void addFaculty() {
        uni.addFaculty(new Faculty(readStr("Название факультета: ")));
        System.out.println("Факультет добавлен.");
    }

    private static void addInstitute() {
        Faculty f = pickFaculty();
        if (f == null) return;
        f.addInstitute(new Institute(readStr("Название кафедры: "), readStr("Адрес кафедры: ")));
        System.out.println("Кафедра добавлена.");
    }

    private static void addEmployee() {
        System.out.println("Тип: 1 - административный, 2 - научный, 3 - преподаватель");
        int type = readInt("Тип: ");
        int ssNo = readInt("Социальный код (число): ");
        String name = readStr("Имя: ");
        String email = readStr("E-mail: ");
        Employee e;
        if (type == 1) {
            e = new AdministrativeEmployee(ssNo, name, email);
        } else if (type == 2) {
            e = new ResearchAssociate(ssNo, name, email, readStr("Область исследований: "));
        } else if (type == 3) {
            e = new Lecturer(ssNo, name, email, readStr("Область исследований: "));
        } else {
            System.out.println("Неверный тип.");
            return;
        }
        employees.add(e);
        System.out.println("Сотрудник добавлен. Всего сотрудников: " + uni.getEmployeeCount());
    }

    private static void assignDean() {
        Faculty f = pickFaculty();
        if (f == null) return;
        Employee e = pickEmployee(null);
        if (e == null) return;
        f.setDean(e);
        System.out.println("Декан назначен: " + e.getName());
    }

    private static void attach() {
        ResearchAssociate r = (ResearchAssociate) pickEmployee(ResearchAssociate.class);
        if (r == null) return;
        Faculty f = pickFaculty();
        if (f == null) return;
        if (f.getInstitutes().isEmpty()) {
            System.out.println("В факультете нет кафедр.");
            return;
        }
        for (int i = 0; i < f.getInstitutes().size(); i++) {
            System.out.println((i + 1) + ". " + f.getInstitutes().get(i).getName());
        }
        int n = readInt("Номер кафедры: ");
        if (n < 1 || n > f.getInstitutes().size()) { System.out.println("Неверный номер."); return; }
        r.attachToInstitute(f.getInstitutes().get(n - 1));
        System.out.println("Сотрудник прикреплён к кафедре.");
    }

    private static void createProject() {
        String name = readStr("Название проекта: ");
        Date s = readDate("Дата начала (дд.мм.гггг): ");
        Date e = readDate("Дата окончания (дд.мм.гггг): ");
        projects.add(new Project(name, s, e));
        System.out.println("Проект создан.");
    }

    private static void joinProject() {
        ResearchAssociate r = (ResearchAssociate) pickEmployee(ResearchAssociate.class);
        if (r == null) return;
        if (projects.isEmpty()) { System.out.println("Проектов нет."); return; }
        for (int i = 0; i < projects.size(); i++) {
            System.out.println((i + 1) + ". " + projects.get(i).getName());
        }
        int n = readInt("Номер проекта: ");
        if (n < 1 || n > projects.size()) { System.out.println("Неверный номер."); return; }
        int hours = readInt("Количество часов: ");
        r.joinProject(projects.get(n - 1), hours);
        System.out.println("Сотрудник назначен на проект.");
    }

    private static void createCourse() {
        int id = readInt("Номер курса (ID): ");
        String name = readStr("Название курса: ");
        float hours = (float) readInt("Часов в неделю: ");
        courses.add(new Course(id, name, hours));
        System.out.println("Курс создан.");
    }

    private static void assignCourse() {
        Lecturer l = (Lecturer) pickEmployee(Lecturer.class);
        if (l == null) return;
        if (courses.isEmpty()) { System.out.println("Курсов нет."); return; }
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i).getInfo());
        }
        int n = readInt("Номер курса: ");
        if (n < 1 || n > courses.size()) { System.out.println("Неверный номер."); return; }
        l.assignCourse(courses.get(n - 1));
        System.out.println("Курс назначен.");
    }

    private static void showAll() {
        System.out.println("--- Структура университета ---");
        for (Faculty f : uni.getFaculties()) {
            System.out.println("Факультет: " + f.getName()
                    + ", декан: " + (f.getDean() == null ? "не назначен" : f.getDean().getName()));
            for (Institute i : f.getInstitutes()) {
                System.out.println("  Кафедра: " + i.getName() + ", адрес: " + i.getAddress());
                for (ResearchAssociate r : i.getResearchers()) {
                    System.out.println("    " + r.getInfo());
                }
            }
        }
        System.out.println("--- Сотрудники (всего " + uni.getEmployeeCount() + ") ---");
        for (Employee e : employees) System.out.println(e.getInfo());
        System.out.println("--- Проекты ---");
        for (Project p : projects) {
            System.out.println(p.getName() + " (" + fmt.format(p.getStart()) + " - "
                    + fmt.format(p.getEnd()) + "), всего часов: " + p.getTotalHours());
            for (Participation part : p.getParticipations()) {
                System.out.println("  " + part.getAssociate().getName() + ": " + part.getHours() + " ч.");
            }
        }
        System.out.println("--- Курсы ---");
        for (Course c : courses) {
            System.out.print(c.getInfo() + "; преподаватели:");
            for (Lecturer l : c.getLecturers()) System.out.print(" " + l.getName());
            System.out.println();
        }
    }

    private static Faculty pickFaculty() {
        List<Faculty> fs = uni.getFaculties();
        if (fs.isEmpty()) { System.out.println("Факультетов нет."); return null; }
        for (int i = 0; i < fs.size(); i++) System.out.println((i + 1) + ". " + fs.get(i).getName());
        int n = readInt("Номер факультета: ");
        if (n < 1 || n > fs.size()) { System.out.println("Неверный номер."); return null; }
        return fs.get(n - 1);
    }

    private static Employee pickEmployee(Class<?> type) {
        List<Employee> list = new ArrayList<Employee>();
        for (Employee e : employees) {
            if (type == null || type.isInstance(e)) list.add(e);
        }
        if (list.isEmpty()) { System.out.println("Подходящих сотрудников нет."); return null; }
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i).getName());
        }
        int n = readInt("Номер сотрудника: ");
        if (n < 1 || n > list.size()) { System.out.println("Неверный номер."); return null; }
        return list.get(n - 1);
    }

    private static String readStr(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readStr(prompt));
            } catch (NumberFormatException ex) {
                System.out.println("Введите целое число.");
            }
        }
    }

    private static Date readDate(String prompt) {
        while (true) {
            try {
                return fmt.parse(readStr(prompt));
            } catch (ParseException ex) {
                System.out.println("Формат даты: дд.мм.гггг");
            }
        }
    }
}
