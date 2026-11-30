/** The result of a student in one course. */
public class Grade {
    private final String course;
    private final double score;
    private final int hours;

    public Grade(String course, double score, int hours) {
        this.course = course;
        this.score = score;
        this.hours = hours;
    }

    public String getCourse() { return course; }
    public double getScore() { return score; }
    public int getHours() { return hours; }

    /** Converts the score to grade points. Change the scale to match your college. */
    public double getPoints() {
        if (score >= 90) return 4.0;
        if (score >= 85) return 3.7;
        if (score >= 80) return 3.3;
        if (score >= 75) return 3.0;
        if (score >= 70) return 2.7;
        if (score >= 65) return 2.4;
        if (score >= 60) return 2.0;
        if (score >= 50) return 1.0;
        return 0.0;
    }
}