import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** The business logic: add, search, update and delete students. */
public class StudentManager {
    // TreeMap keeps students sorted by ID and makes searching by ID fast
    private final Map<Integer, Student> students = new TreeMap<>();
    private final FileStorage storage;

    public StudentManager(FileStorage storage) {
        this.storage = storage;
        for (Student s : storage.load()) {
            students.put(s.getId(), s);
        }
    }

    /** Returns false if the ID is already used. */
    public boolean addStudent(Student student) {
        if (students.containsKey(student.getId())) return false;
        students.put(student.getId(), student);
        save();
        return true;
    }

    /** Returns null if no student has this ID. */
    public Student findById(int id) {
        return students.get(id);
    }

    public void updateStudent(Student student, String newName, String newMajor) {
        student.setName(newName);
        student.setMajor(newMajor);
        save();
    }

    public void addGrade(Student student, Grade grade) {
        student.setGrade(grade);
        save();
    }

    /** Returns false if no student has this ID. */
    public boolean deleteStudent(int id) {
        if (students.remove(id) == null) return false;
        save();
        return true;
    }

    public List<Student> getAll() {
        return new ArrayList<>(students.values());
    }

    private void save() {
        storage.save(students.values());
    }
}