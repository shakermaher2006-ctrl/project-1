import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/** A single student and the grades of his or her courses. */
public class Student {
    private final int id;
    private String name;
    private String major;
    // Key: course name in lower case, so "Math" and "math" are the same course
    private final Map<String, Grade> grades = new LinkedHashMap<>();

    public Student(int id, String name, String major) {
        this.id = id;
        this.name = name;
        this.major = major;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getMajor() { return major; }

    public void setName(String name) { this.name = name; }
    public void setMajor(String major) { this.major = major; }

    /** Adds a grade. If the course already exists, its grade is replaced. */
    public void setGrade(Grade grade) {
        grades.put(grade.getCourse().toLowerCase(), grade);
    }

    public Collection<Grade> getGrades() {
        return grades.values();
    }

    /** Average score (0 - 100). Returns 0 if there are no grades. */
    public double getAverage() {
        if (grades.isEmpty()) return 0;
        double total = 0;
        for (Grade g : grades.values()) {
            total += g.getScore();
        }
        return total / grades.size();
    }

    /** GPA (0 - 4) weighted by credit hours. Returns 0 if there are no grades. */
    public double getGpa() {
        double points = 0;
        int hours = 0;
        for (Grade g : grades.values()) {
            points += g.getPoints() * g.getHours();
            hours += g.getHours();
        }
        return hours == 0 ? 0 : points / hours;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Major: %s | Average: %.2f | GPA: %.2f",
                id, name, major, getAverage(), getGpa());
    }
}