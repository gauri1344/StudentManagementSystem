import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

// Student class
class Student {
    private String name;
    private String rollNo;
    private String course;

    public Student(String name, String rollNo, String course) {
        this.name = name;
        this.rollNo = rollNo;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getCourse() {
        return course;
    }
}

// Main GUI class
public class StudentManagementSystem extends JFrame {

    JTextField nameField, rollField, courseField;
    JTable table;
    DefaultTableModel model;

    StudentManagementSystem() {

        setTitle("Student Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
            "STUDENT MANAGEMENT SYSTEM",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(Color.BLUE);

        add(heading, BorderLayout.NORTH);

        // Input panel
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        nameField = new JTextField();
        rollField = new JTextField();
        courseField = new JTextField();

        panel.add(new JLabel("Student Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Roll Number:"));
        panel.add(rollField);

        panel.add(new JLabel("Course:"));
        panel.add(courseField);

        JButton addButton = new JButton("Add Student");
        JButton deleteButton = new JButton("Delete Student");

        panel.add(addButton);
        panel.add(deleteButton);

        add(panel, BorderLayout.CENTER);

        // Table
        model = new DefaultTableModel();
        model.addColumn("Name");
        model.addColumn("Roll Number");
        model.addColumn("Course");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.SOUTH);

        // Add student button
        addButton.addActionListener(e -> {

            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();
            String course = courseField.getText().trim();

            if (name.isEmpty() || roll.isEmpty() || course.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Please fill all fields!"
                );
                return;
            }

            Student student = new Student(name, roll, course);

            model.addRow(new Object[]{
                student.getName(),
                student.getRollNo(),
                student.getCourse()
            });

            JOptionPane.showMessageDialog(
                this, "Student Added Successfully!"
            );

            nameField.setText("");
            rollField.setText("");
            courseField.setText("");
        });

        // Delete student button
        deleteButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {
                model.removeRow(row);
                JOptionPane.showMessageDialog(
                    this, "Student Deleted Successfully!"
                );
            } else {
                JOptionPane.showMessageDialog(
                    this, "Please select a student!"
                );
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new StudentManagementSystem();
    }
}
