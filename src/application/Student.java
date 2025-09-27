import java.util.*;

public class Student {
    private final String id;
    private final List<Submission> submissions = new ArrayList<>();

    public Student(String id) { this.id = id; }
    public String getId() { return id; }
    public void addSubmission(Submission s) { submissions.add(s); }
}