public class Course {
    private String name;
    private int credit;
    
    // Just a simple course with name and credit
    public Course(String name, int credit) {
        this.name = name;
        this.credit = credit;
    }
    
    // Getter for name
    public String getName() {
        return name;
    }
    
    // Getter for credit
    public int getCredit() {
        return credit;
    }
    
    // equals method - courses are same if names are same
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course other = (Course) obj;
        return this.name.equals(other.name);
    }
}