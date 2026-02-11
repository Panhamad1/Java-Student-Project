import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static School school = new School("ABC School");
    
    public static void main(String[] args) {
        createTestData();
        
        System.out.println("=== WELCOME TO " + school.getName() + " ===");
        
        while (true) {
            System.out.println("\n1. Student Login");
            System.out.println("2. Manager Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            if (choice == 1) {
                studentLogin();
            } else if (choice == 2) {
                managerLogin();
            } else if (choice == 3) {
                System.out.println("Goodbye!");
                break;
            }
        }
    }
    
    static void createTestData() {
        // Create a manager with password "manager123"
        Manager manager = new Manager("Mr. Smith", "smith@school.com", 5000, "manager123");
        school.addManager(manager);
        
        // Create a student with password "student123"
        Student student = new Student("Alice", "alice@email.com", 18, "student123");
        student.updatePhone("student123", "1234567890"); // Set phone with password
        school.addStudent(student);
        
        // Create courses
        school.addCourse(new Course("Math", 3));
        school.addCourse(new Course("Science", 4));
        
        System.out.println("Test data created!");
        System.out.println("Student: ID=1000, Password=student123");
        System.out.println("Manager: ID=100, Password=manager123");
    }
    
    static void studentLogin() {
        System.out.print("\nStudent ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        if (school.studentLogin(id, password)) {
            studentMenu();
        } else {
            System.out.println("Wrong ID or password!");
        }
    }
    
    static void studentMenu() {
        Student student = school.getCurrentStudent();
        
        while (true) {
            System.out.println("\n=== STUDENT MENU ===");
            System.out.println("1. View My Info");
            System.out.println("2. Change Phone");
            System.out.println("3. Change Email");
            System.out.println("4. Change Age");
            System.out.println("5. Change Password");
            System.out.println("6. Logout");
            System.out.print("Choose: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            if (choice == 1) {
                student.showInfo();
                
            } else if (choice == 2) {
                System.out.print("Current Password: ");
                String pass = scanner.nextLine();
                System.out.print("New Phone: ");
                String phone = scanner.nextLine();
                
                if (student.updatePhone(pass, phone)) {
                    System.out.println("Phone updated!");
                } else {
                    System.out.println("Wrong password!");
                }
                
            } else if (choice == 3) {
                System.out.print("Current Password: ");
                String pass = scanner.nextLine();
                System.out.print("New Email: ");
                String email = scanner.nextLine();
                
                if (student.updateEmail(pass, email)) {
                    System.out.println("Email updated!");
                } else {
                    System.out.println("Wrong password!");
                }
                
            } else if (choice == 4) {
                System.out.print("Current Password: ");
                String pass = scanner.nextLine();
                System.out.print("New Age: ");
                int age = scanner.nextInt();
                scanner.nextLine();
                
                if (student.updateAge(pass, age)) {
                    System.out.println("Age updated!");
                } else {
                    System.out.println("Wrong password!");
                }
                
            } else if (choice == 5) {
                System.out.print("Current Password: ");
                String oldPass = scanner.nextLine();
                System.out.print("New Password: ");
                String newPass = scanner.nextLine();
                
                if (student.changePassword(oldPass, newPass)) {
                    System.out.println("Password changed!");
                } else {
                    System.out.println("Wrong current password!");
                }
                
            } else if (choice == 6) {
                school.logout();
                break;
            }
        }
    }
    
    static void managerLogin() {
        System.out.print("\nManager ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        if (school.managerLogin(id, password)) {
            managerMenu();
        } else {
            System.out.println("Wrong ID or password!");
        }
    }
    
    static void managerMenu() {
        Manager manager = school.getCurrentManager();
        
        while (true) {
            System.out.println("\n=== MANAGER MENU ===");
            System.out.println("1. View My Info");
            System.out.println("2. Change Phone/Email/Password");
            System.out.println("3. View All Students");
            System.out.println("4. View All Courses");
            System.out.println("5. Create New Student");
            System.out.println("6. Create New Course");
            System.out.println("7. Logout");
            System.out.print("Choose: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            if (choice == 1) {
                manager.showInfo();
                
            } else if (choice == 2) {
                System.out.print("Current Password: ");
                String pass = scanner.nextLine();
                
                System.out.print("New Phone (or press Enter to skip): ");
                String phone = scanner.nextLine();
                if (!phone.isEmpty()) {
                    manager.updatePhone(pass, phone);
                }
                
                System.out.print("New Email (or press Enter to skip): ");
                String email = scanner.nextLine();
                if (!email.isEmpty()) {
                    manager.updateEmail(pass, email);
                }
                
                System.out.print("New Password (or press Enter to skip): ");
                String newPass = scanner.nextLine();
                if (!newPass.isEmpty()) {
                    manager.changePassword(pass, newPass);
                }
                
            } else if (choice == 3) {
                school.showAllStudents();
                
            } else if (choice == 4) {
                school.showAllCourses();
                
            } else if (choice == 5) {
                System.out.print("Student Name: ");
                String name = scanner.nextLine();
                
                System.out.print("Student Email: ");
                String email = scanner.nextLine();
                
                System.out.print("Student Age: ");
                int age = scanner.nextInt();
                scanner.nextLine();
                
                System.out.print("Student Password: ");
                String password = scanner.nextLine();
                
                Student newStudent = manager.createStudent(name, email, age, password);
                if (school.addStudent(newStudent)) {
                    System.out.println("Student created! ID: " + newStudent.getId());
                } else {
                    System.out.println("Cannot add student (school full)");
                }
                
            } else if (choice == 6) {
                System.out.print("Course Name: ");
                String name = scanner.nextLine();
                
                System.out.print("Course Credits: ");
                int credit = scanner.nextInt();
                scanner.nextLine();
                
                Course newCourse = manager.createCourse(name, credit);
                if (school.addCourse(newCourse)) {
                    System.out.println("Course created!");
                } else {
                    System.out.println("Cannot add course (school full)");
                }
                
            } else if (choice == 7) {
                school.logout();
                break;
            }
        }
    }
}