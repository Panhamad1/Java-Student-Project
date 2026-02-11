public class Student {
    private static int nextId = 1000;
    
    private String name;
    private String password;
    private String email;
    private String phone;
    private int age;
    private int id;
    
    // Constructor - student creates their own password
    public Student(String name, String email, int age, String password) {
        this.id = nextId++;
        this.name = name;
        this.email = email;
        this.age = age;
        this.password = password; // Student chooses password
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
    
    public int getAge() {
        return age;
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
    
    public boolean updateAge(String currentPassword, int newAge) {
        if (login(currentPassword)) {
            this.age = newAge;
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
    
    // ===== SHOW INFO =====
    public void showInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Age: " + age);
    }
    
    // equals method
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student other = (Student) obj;
        return this.id == other.id;
    }
}