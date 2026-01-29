import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    // INSERT logic: Sends student data from the UI to the MySQL table
    public boolean addStudent(Student s) {
        String sql = "INSERT INTO students (name, roll_no, department, email, phone, marks) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, s.getName());
            pstmt.setString(2, s.getRollNo());
            pstmt.setString(3, s.getDepartment());
            pstmt.setString(4, s.getEmail());
            pstmt.setString(5, s.getPhone());
            pstmt.setDouble(6, s.getMarks());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    // SELECT logic: Pulls all records from the database to show in the GUI Table
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Student(
                        rs.getString("name"), rs.getString("roll_no"),
                        rs.getString("department"), rs.getString("email"),
                        rs.getString("phone"), rs.getDouble("marks")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // DELETE logic: Removes a student record using their unique Roll Number
    public boolean deleteStudent(String rollNo) {
        String sql = "DELETE FROM students WHERE roll_no = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, rollNo);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
}