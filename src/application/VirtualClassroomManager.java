import java.util.*;  
import java.util.logging.Level;  
import java.util.logging.Logger;   
public class VirtualClassroomManager {  
    private static final Logger logger = Logger.getLogger(VirtualClassroomManager.class.getName());  
    private final Map<String, Classroom> classrooms = new HashMap<>();    
    public static void main(String[] args) {  
        VirtualClassroomManager app = new VirtualClassroomManager();  
        app.run();  
    }  
    private void run() {  
        printIntro();  
        try (Scanner scanner = new Scanner(System.in)) {  
            boolean exit = false;  
            while (!exit) {  
                System.out.print("> ");  
                String line = scanner.nextLine();  
                if (line == null) continue;  
                line = line.trim();  
                if (line.isEmpty()) continue;  

                try {  
                    exit = handleCommand(line);  
                } catch (Exception ex) {  
                    logger.log(Level.SEVERE, "Unhandled error while processing command: " + line, ex);  
                    System.out.println("Error processing command. See logs for details.");  
                }  
            }  
        }  
        System.out.println("Exiting Virtual Classroom Manager. Goodbye!");  
    }  

    private void printIntro() {  
        System.out.println("=== Virtual Classroom Manager ===");  
        System.out.println("Commands:");  
        System.out.println("  add_classroom <class_name>");  
        System.out.println("  list_classrooms");  
        System.out.println("  remove_classroom <class_name>");  
        System.out.println("  add_student <student_id> <class_name>");  
        System.out.println("  list_students <class_name>");  
        System.out.println("  schedule_assignment <class_name> <assignment_details>");  
        System.out.println("  submit_assignment <student_id> <class_name> <assignment_details>");  
        System.out.println("  help");  
        System.out.println("  exit");  
        System.out.println("Initial State: Classrooms=0, Students=0, Assignments=0");  
        System.out.println("=================================");  
    }  

   
    private boolean handleCommand(String line) {  
        String[] tokens = tokenize(line);  
        if (tokens.length == 0) return false;  

        String cmd = tokens[0].toLowerCase();  
        switch (cmd) {  
            case "add_classroom":  
                ensureArgs(tokens, 2);  
                addClassroom(tokens[1]);  
                break;  
            case "list_classrooms":  
                listClassrooms();  
                break;  
            case "remove_classroom":  
                ensureArgs(tokens, 2);  
                removeClassroom(tokens[1]);  
                break;  
            case "add_student":  
                ensureArgs(tokens, 3);  
                addStudent(tokens[1], tokens[2]);  
                break;  
            case "list_students":  
                ensureArgs(tokens, 2);  
                listStudents(tokens[1]);  
                break;  
            case "schedule_assignment":  
                ensureArgs(tokens, 3);  
                String classNameSA = tokens[1];  
                String assignmentDetailsSA = line.substring(line.indexOf(classNameSA) + classNameSA.length()).trim();  
                scheduleAssignment(classNameSA, assignmentDetailsSA);  
                break;  
            case "submit_assignment":  
                ensureArgs(tokens, 4);  
                String studentIdSA = tokens[1];  
                String classNameSA2 = tokens[2];  
                String assignmentDetailsSA2 = line.substring(line.indexOf(classNameSA2) + classNameSA2.length()).trim();  
                submitAssignment(studentIdSA, classNameSA2, assignmentDetailsSA2);  
                break;  
            case "help":  
                printIntro();  
                break;  
            case "exit":  
                return true;  
            default:  
                System.out.println("Unknown command. Type 'help' for list of commands.");  
        }  
        return false;  
    }  
 

    private String[] tokenize(String line) {  
        return line.trim().split("\\s+");  
    }  

    private void ensureArgs(String[] tokens, int min) {  
        if (tokens.length < min) {  
            throw new IllegalArgumentException("Insufficient arguments for command. Expected at least " + min + " tokens.");  
        }  
   
    public  void addClassroom(String name) {  
        if (name == null || name.isBlank()) {  
            System.out.println("Class name cannot be empty.");  
            return;  
        }  
        if (classrooms.containsKey(name)) {  
            System.out.println("Classroom '" + name + "' already exists.");  
            return;  
        }  
        Classroom c = new Classroom(name);  
        classrooms.put(name, c);  
        logger.info("Created classroom: " + name);  
        System.out.println("Classroom \"" + name + "\" has been created.");  
    }  

    public void listClassrooms() {  
        if (classrooms.isEmpty()) {  
            System.out.println("No classrooms available.");  
            return;  
        }  
        System.out.println("Classrooms:");  
        for (String name : new TreeSet<>(classrooms.keySet())) {  
            Classroom c = classrooms.get(name);  
            System.out.println("- " + name + " (Students: " + c.getStudentCount() + ", Assignments: " + c.getAssignmentCount() + ")");  
        }  
    }  

    public void removeClassroom(String name) {  
        Classroom removed = classrooms.remove(name);  
        if (removed == null) {  
            System.out.println("Classroom '" + name + "' not found.");  
        } else {  
            logger.info("Removed classroom: " + name);  
            System.out.println("Classroom \"" + name + "\" has been removed.");  
        }  
    }  
 
    public void addStudent(String studentId, String className) {  
        Classroom c = classrooms.get(className);  
        if (c == null) {  
            System.out.println("Classroom '" + className + "' not found.");  
            return;  
        }  
        if (studentId == null || studentId.isBlank()) {  
            System.out.println("Student ID cannot be empty.");  
            return;  
        }  
        boolean added = c.addStudent(new Student(studentId));  
        if (added) {  
            logger.info("Enrolled student " + studentId + " in " + className);  
            System.out.println("Student [" + studentId + "] has been enrolled in [" + className + "].");  
        } else {
        boolean added = c.addStudent(new Student(studentId));
        if (added) {
            logger.info("Enrolled student " + studentId + " in " + className);
            System.out.println("Student [" + studentId + "] has been enrolled in [" + className + "].");
        } else {
           
            System.out.println("Student [" + studentId + "] is already enrolled in [" + className + "].");
        }
    }

    public void listStudents(String className) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom '" + className + "' not found.");
            return;
        }
        List<Student> students = c.getStudents();
        System.out.println("Students in [" + className + "] (" + students.size() + "):");
        for (Student s : students) {
            System.out.println("- " + s.getId());
        }
    }

    public  void scheduleAssignment(String className, String assignmentDetails) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom '" + className + "' not found.");
            return;
        }
        if (assignmentDetails == null || assignmentDetails.isBlank()) {
            System.out.println("Assignment details cannot be empty.");
            return;
        }
        c.scheduleAssignment(new Assignment(assignmentDetails));
        logger.info("Scheduled assignment in " + className + ": " + assignmentDetails);
        System.out.println("Scheduled assignment for [" + className + "]: " + assignmentDetails);
    }

    public void submitAssignment(String studentId, String className, String assignmentDetails) {
        Classroom c = classrooms.get(className);
        if (c == null) {
            System.out.println("Classroom '" + className + "' not found.");
            return;
        }
        if (assignmentDetails == null || assignmentDetails.isBlank()) {
            System.out.println("Submission details cannot be empty.");
            return;
        }
        boolean submitted = c.submitAssignment(studentId, new Submission(assignmentDetails));
        if (submitted) {
            logger.info("Student " + studentId + " submitted to " + className + ": " + assignmentDetails);
            System.out.println("Submission received from [" + studentId + "] for [" + className + "]: " + assignmentDetails);
        } else {
            System.out.println("Submission failed: student not found or no such assignment.");
        }
    }
}
