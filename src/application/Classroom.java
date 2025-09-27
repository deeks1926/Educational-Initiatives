class Classroom {
    private final String name;
    private final List<Student> students = new ArrayList<>();
    private final List<Assignment> assignments = new ArrayList<>();
    private final List<Submission> submissions = new ArrayList<>(); 
    public Classroom(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public boolean addStudent(Student s) {
        for (Student existing : students) {
            if (existing.getId().equals(s.getId())) return false; 
        }
        students.add(s);
        return true;
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public int getStudentCount() { return students.size(); }

    public void scheduleAssignment(Assignment a) {
        assignments.add(a);
    }

    public int getAssignmentCount() { return assignments.size(); }

    public boolean submitAssignment(String studentId, Submission sub) {
        boolean exists = students.stream().anyMatch(s -> s.getId().equals(studentId));
        if (!exists) return false;
        submissions.add(sub);
        return true;
    }
}