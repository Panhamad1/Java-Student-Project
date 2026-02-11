public class Manager {
    private static int nextManagerId = 100;
    
    private String name;
    private double salary;
    private String password;
    private String email;
    private String phone;
    private int id;
    
    // Constructor - manager creates their own password
    public Manager(String name, String email, double salary, String password) {
        this.id = nextManagerId++;
        this.name = name;
        this.email = email;
        this.salary = salary;
        this.password = password; // Manager chooses password
    }
    
    // ===== GETTERS =====
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public double getSalary() {
        return salary;
    }
    
    // ===== LOGIN =====
    public boolean login(String inputPassword) {
        return this.password.equals(inputPassword);
    }
    
    // ===== UPDATE INFO (NEED PASSWORD) =====
    public boolean updatePhone(String currentPassword, String newPhone) {
        if (login(currentPassword)) {
            this.phone = newPhone;
            return true;
        }
        return false;
    }
    
    public boolean updateEmail(String currentPassword, String newEmail) {
        if (login(currentPassword)) {
            this.email = newEmail;
            return true;
        }
        return false;
    }
    
    public boolean changePassword(String currentPassword, String newPassword) {
        if (login(currentPassword)) {
            this.password = newPassword;
            return true;
        }
        return false;
    }
    
    // ===== MANAGER ACTIONS =====
    // Manager creates a student
    public Student createStudent(String name, String email, int age, String password) {
        return new Student(name, email, age, password);
    }
    
    // Manager creates a course
    public Course createCourse(String name, int credit) {
        return new Course(name, credit);
    }
    
    // ===== SHOW INFO =====
    public void showInfo() {
        System.out.println("Manager ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Salary: $" + salary);
    }
    
    // equals method
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Manager other = (Manager) obj;
        return this.id == other.id;
    }
}