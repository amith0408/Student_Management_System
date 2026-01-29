import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UI extends JFrame {
    private StudentDAO dao = new StudentDAO();
    private JTable table;
    private DefaultTableModel tableModel;

    public UI() {
        // Window Configuration
        setTitle("SmartStudent Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- Header Section ---
        JPanel header = new JPanel();
        header.setBackground(new Color(52, 73, 94));
        JLabel title = new JLabel("🎓 Student Management Admin Panel");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // --- Center Section: Table ---
        String[] columns = {"Roll No", "Name", "Department", "Marks", "Email"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Bottom Section: Action Buttons ---
        JPanel footer = new JPanel();
        JButton btnAdd = new JButton("Add Student");
        JButton btnDelete = new JButton("Delete Record");
        JButton btnRefresh = new JButton("Refresh Data");

        footer.add(btnAdd);
        footer.add(btnDelete);
        footer.add(btnRefresh);
        add(footer, BorderLayout.SOUTH);

        // --- Logic for Buttons ---

        // Load Data from Database
        btnRefresh.addActionListener(e -> refreshTable());

        // Add Student Popup
        btnAdd.addActionListener(e -> {
            JTextField nameField = new JTextField();
            JTextField rollField = new JTextField();
            JTextField deptField = new JTextField();
            JTextField marksField = new JTextField();

            Object[] message = {
                    "Name:", nameField,
                    "Roll No:", rollField,
                    "Department:", deptField,
                    "Marks:", marksField
            };

            int option = JOptionPane.showConfirmDialog(null, message, "Add New Student", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    String name = nameField.getText();
                    String roll = rollField.getText();
                    String dept = deptField.getText();
                    double marks = Double.parseDouble(marksField.getText());

                    Student s = new Student(name, roll, dept, "n/a", "n/a", marks);
                    if(dao.addStudent(s)) {
                        JOptionPane.showMessageDialog(this, "Student Added!");
                        refreshTable();
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid Input. Please check your data.");
                }
            }
        });

        // Delete Student Logic
        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String roll = table.getValueAt(selectedRow, 0).toString();
                if(dao.deleteStudent(roll)) {
                    JOptionPane.showMessageDialog(this, "Record Deleted!");
                    refreshTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Select a student from the table first.");
            }
        });

        refreshTable(); // Initial load
    }

    private void refreshTable() {
        tableModel.setRowCount(0); // Clear current table rows
        List<Student> list = dao.getAllStudents();
        for (Student s : list) {
            tableModel.addRow(new Object[]{s.getRollNo(), s.getName(), s.getDepartment(), s.getMarks(), s.getEmail()});
        }
    }
}