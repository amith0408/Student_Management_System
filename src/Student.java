public class Student {
    private int id;
    private String name, rollNo, department, email, phone;
    private double marks;

    // Constructor for creating new students
    public Student(String name, String rollNo, String department, String email, String phone, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.department = department;
        this.email = email;
        this.phone = phone;
        this.marks = marks;
    }

    // Getters
    public String getName() { return name; }
    public String getRollNo() { return rollNo; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public double getMarks() { return marks; }
}