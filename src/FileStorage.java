import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Saves and loads students from a text file.
 * One line per student:  id|name|major|course:score:hours;course:score:hours
 */
public class FileStorage {
    private final Path file;

    public FileStorage(String fileName) {
        this.file = Path.of(fileName);
    }

    public List<Student> load() {
        List<Student> students = new ArrayList<>();
        if (!Files.exists(file)) return students;

        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                if (line.isBlank()) continue;
                String[] parts = line.split("\\|", -1);
                Student s = new Student(Integer.parseInt(parts[0]), parts[1], parts[2]);
                if (!parts[3].isEmpty()) {
                    for (String item : parts[3].split(";")) {
                        String[] g = item.split(":");
                        s.setGrade(new Grade(g[0], Double.parseDouble(g[1]), Integer.parseInt(g[2])));
                    }
                }
                students.add(s);
            }
        } catch (IOException | RuntimeException e) {
            // Stop here so that a damaged file is never overwritten
            throw new IllegalStateException("Could not read " + file + ": " + e.getMessage(), e);
        }
        return students;
    }

    public void save(Collection<Student> students) {
        List<String> lines = new ArrayList<>();
        for (Student s : students) {
            List<String> grades = new ArrayList<>();
            for (Grade g : s.getGrades()) {
                grades.add(g.getCourse() + ":" + g.getScore() + ":" + g.getHours());
            }
            lines.add(s.getId() + "|" + s.getName() + "|" + s.getMajor() + "|" + String.join(";", grades));
        }
        try {
            if (file.getParent() != null) Files.createDirectories(file.getParent());
            Files.write(file, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Error: could not save data (" + e.getMessage() + ")");
        }
    }
}