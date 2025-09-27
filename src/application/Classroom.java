import java.util.*;

public class Classroom {
    private final String name;
    private final Map<String, Student> students = new HashMap<>();
    private final List<Assignment> assignments = new ArrayList<>();

    public Classroom(String name) { this.name = name; }

    public boolean addStudent(Student s) {
        if (students.containsKey(s.getId())) return false;
        students.put(s.getId(), s);
        return true;
    }

    public List<Student> getStudents() {
        return new ArrayList<>(students.values());
    }

    public int getStudentCount() { return students.size(); }
    public int getAssignmentCount() { return assignments.size(); }

    public void scheduleAssignment(Assignment a) { assignments.add(a); }

    public boolean submitAssignment(String studentId, Submission submission) {
        Student s = students.get(studentId);
        if (s == null) return false;
        if (assignments.isEmpty()) return false;
        s.addSubmission(submission);
        return true;
    }
}