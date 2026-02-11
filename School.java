public class School {
    private String name;
    
    // Arrays with size 5
    private Manager[] managers = new Manager[5];
    private int managerCount = 0;
    
    private Student[] students = new Student[5];
    private int studentCount = 0;
    
    private Course[] courses = new Course[5];
    private int courseCount = 0;
    
    // Track who is logged in
    private Student currentStudent = null;
    private Manager currentManager = null;
    
    public School(String name) {
        this.name = name;
    }
    
    // ===== GETTERS =====
    public String getName() {
        return name;
    }
    
    public Student getCurrentStudent() {
        return currentStudent;
    }
    
    public Manager getCurrentManager() {
        return currentManager;
    }
    
    // ===== LOGIN SYSTEM =====
    public boolean studentLogin(int studentId, String password) {
        // Find student
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == studentId) {
                if (students[i].login(password)) {
                    currentStudent = students[i];
                    System.out.println("Welcome, " + students[i].getName() + "!");
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean managerLogin(int managerId, String password) {
        // Find manager
        for (int i = 0; i < managerCount; i++) {
            if (managers[i].getId() == managerId) {
                if (managers[i].login(password)) {
                    currentManager = managers[i];
                    System.out.println("Welcome, Manager " + managers[i].getName() + "!");
                    return true;
                }
            }
        }
        return false;
    }
    
    public void logout() {
        if (currentStudent != null) {
            System.out.println("Goodbye, " + currentStudent.getName() + "!");
            currentStudent = null;
        }
        if (currentManager != null) {
            System.out.println("Goodbye, Manager " + currentManager.getName() + "!");
            currentManager = null;
        }
    }
    
    // ===== ADD TO SCHOOL =====
    public boolean addManager(Manager manager) {
        if (managerCount < 5) {
            managers[managerCount] = manager;
            managerCount++;
            return true;
        }
        return false;
    }
    
    public boolean addStudent(Student student) {
        if (studentCount < 5) {
            students[studentCount] = student;
            studentCount++;
            return true;
        }
        return false;
    }
    
    public boolean addCourse(Course course) {
        if (courseCount < 5) {
            courses[courseCount] = course;
            courseCount++;
            return true;
        }
        return false;
    }
    
    // ===== SHOW ALL =====
    public void showAllStudents() {
        System.out.println("\n=== ALL STUDENTS ===");
        for (int i = 0; i < studentCount; i++) {
            System.out.println((i+1) + ". ID: " + students[i].getId() + 
                             " - " + students[i].getName());
        }
    }
    
    public void showAllCourses() {
        System.out.println("\n=== ALL COURSES ===");
        for (int i = 0; i < courseCount; i++) {
            System.out.println((i+1) + ". " + courses[i].getName() + 
                             " (" + courses[i].getCredit() + " credits)");
        }
    }
    
    public void showAllManagers() {
        System.out.println("\n=== ALL MANAGERS ===");
        for (int i = 0; i < managerCount; i++) {
            System.out.println((i+1) + ". ID: " + managers[i].getId() + 
                             " - " + managers[i].getName());
        }
    }
    
    // ===== FIND BY ID =====
    public Student findStudent(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }
        return null;
    }
    
    public Course findCourse(String name) {
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getName().equals(name)) {
                return courses[i];
            }
        }
        return null;
    }
    
    public Manager findManager(int id) {
        for (int i = 0; i < managerCount; i++) {
            if (managers[i].getId() == id) {
                return managers[i];
            }
        }
        return null;
    }
}