import java.util.Scanner;
added.
/** The console menu. */
public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static StudentManager manager;

    public static void main(String[] args) {
        manager = new StudentManager(new FileStorage("data/students.txt"));

        while (true) {
            printMenu();
            switch (readInt("Choose: ", 0, 7)) {
                case 1 -> addStudent();
                case 2 -> addGrade();
                case 3 -> showReport();
                case 4 -> searchStudent();
                case 5 -> updateStudent();
                case 6 -> deleteStudent();
                case 7 -> listStudents();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== Student Management System =====");
        System.out.println("1. Add student");
        System.out.println("2. Add or change a grade");
        System.out.println("3. Show GPA and average");
        System.out.println("4. Search by ID");
        System.out.println("5. Update student");
        System.out.println("6. Delete student");
        System.out.println("7. List all students");
        System.out.println("0. Exit");
    }

    private static void addStudent() {
        int id = readInt("ID: ", 1, Integer.MAX_VALUE);
        if (manager.findById(id) != null) {
            System.out.println("This ID already exists.");
            return;
        }
        String name = readText("Name: ");
        String major = readText("Major: ");
        manager.addStudent(new Student(id, name, major));
        System.out.println("Student added.");
    }

    private static void addGrade() {
        Student s = askForStudent();
        if (s == null) return;
        String course = readText("Course: ");
        double score = readScore("Score (0-100): ");
        int hours = readInt("Credit hours (1-6): ", 1, 6);
        manager.addGrade(s, new Grade(course, score, hours));
        System.out.println("Grade saved.");
    }

    private static void showReport() {
        Student s = askForStudent();
        if (s == null) return;
        System.out.println(s);
        if (s.getGrades().isEmpty()) {
            System.out.println("No grades yet.");
            return;
        }
        System.out.printf("%-20s %8s %6s %7s%n", "Course", "Score", "Hours", "Points");
        for (Grade g : s.getGrades()) {
            System.out.printf("%-20s %8.2f %6d %7.1f%n",
                    g.getCourse(), g.getScore(), g.getHours(), g.getPoints());
        }
    }

    private static void searchStudent() {
        Student s = askForStudent();
        if (s != null) System.out.println(s);
    }

    private static void updateStudent() {
        Student s = askForStudent();
        if (s == null) return;
        System.out.println("Press Enter to keep the old value.");
        String name = readOptionalText("New name (" + s.getName() + "): ", s.getName());
        String major = readOptionalText("New major (" + s.getMajor() + "): ", s.getMajor());
        manager.updateStudent(s, name, major);
        System.out.println("Student updated.");
    }

    private static void deleteStudent() {
        Student s = askForStudent();
        if (s == null) return;
        System.out.println(s);
        if (readLine("Delete this student? (y/n): ").equalsIgnoreCase("y")) {
            manager.deleteStudent(s.getId());
            System.out.println("Student deleted.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private static void listStudents() {
        if (manager.getAll().isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        for (Student s : manager.getAll()) {
            System.out.println(s);
        }
    }

    // ---------- Input helpers ----------

    /** Asks for an ID and returns the student, or null if not found. */
    private static Student askForStudent() {
        Student s = manager.findById(readInt("Student ID: ", 1, Integer.MAX_VALUE));
        if (s == null) System.out.println("Student not found.");
        return s;
    }

    private static String readLine(String message) {
        System.out.print(message);
        if (!input.hasNextLine()) System.exit(0); // input was closed
        return input.nextLine().trim();
    }

    private static int readInt(String message, int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(readLine(message));
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException e) {
                // not a number: show the error below and ask again
            }
            System.out.println("Invalid number, try again.");
        }
    }

    private static double readScore(String message) {
        while (true) {
            try {
                double value = Double.parseDouble(readLine(message));
                if (value >= 0 && value <= 100) return value;
            } catch (NumberFormatException e) {
                // not a number: show the error below and ask again
            }
            System.out.println("Score must be between 0 and 100.");
        }
    }

    private static String readText(String message) {
        while (true) {
            String text = readLine(message);
            if (isValidText(text)) return text;
            System.out.println("Text cannot be empty or contain | ; :");
        }
    }

    private static String readOptionalText(String message, String oldValue) {
        while (true) {
            String text = readLine(message);
            if (text.isEmpty()) return oldValue;
            if (isValidText(text)) return text;
            
            System.out.println("Text cannot contain | ; :");
        }
    }

    // These characters are used as separators in the data file
    private static boolean isValidText(String text) {
        return !text.isEmpty() && !text.matches(".*[|;:].*");
    }
}
// Added sample student data
// Seed