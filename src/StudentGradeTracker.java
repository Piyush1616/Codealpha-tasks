import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StudentGradeTracker extends JFrame {

    private JTextField nameField, gradeField;
    private JTextArea reportArea;

    private ArrayList<String> studentNames = new ArrayList<>();
    private ArrayList<Integer> studentGrades = new ArrayList<>();

    public StudentGradeTracker() {

        setTitle("Student Grade Tracker");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel nameLabel = new JLabel("Student Name:");
        nameField = new JTextField(15);

        JLabel gradeLabel = new JLabel("Grade:");
        gradeField = new JTextField(5);

        JButton addButton = new JButton("Add Student");
        JButton reportButton = new JButton("Show Report");

        reportArea = new JTextArea(20, 40);
        reportArea.setEditable(false);

        add(nameLabel);
        add(nameField);
        add(gradeLabel);
        add(gradeField);
        add(addButton);
        add(reportButton);
        add(new JScrollPane(reportArea));

        addButton.addActionListener(e -> addStudent());
        reportButton.addActionListener(e -> showReport());

        setVisible(true);
    }

    private void addStudent() {
        try {
            String name = nameField.getText();
            int grade = Integer.parseInt(gradeField.getText());

            studentNames.add(name);
            studentGrades.add(grade);

            JOptionPane.showMessageDialog(this,
                    "Student Added Successfully!");

            nameField.setText("");
            gradeField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid grade.");
        }
    }

    private void showReport() {

        if (studentGrades.isEmpty()) {
            reportArea.setText("No student data available.");
            return;
        }

        int total = 0;
        int highest = studentGrades.get(0);
        int lowest = studentGrades.get(0);

        StringBuilder report = new StringBuilder();

        report.append("===== STUDENT REPORT =====\n\n");

        for (int i = 0; i < studentNames.size(); i++) {

            report.append(studentNames.get(i))
                    .append(" : ")
                    .append(studentGrades.get(i))
                    .append("\n");

            total += studentGrades.get(i);

            if (studentGrades.get(i) > highest)
                highest = studentGrades.get(i);

            if (studentGrades.get(i) < lowest)
                lowest = studentGrades.get(i);
        }

        double average = (double) total / studentGrades.size();

        report.append("\n------------------------\n");
        report.append("Average Score: ").append(average).append("\n");
        report.append("Highest Score: ").append(highest).append("\n");
        report.append("Lowest Score: ").append(lowest).append("\n");

        reportArea.setText(report.toString());
    }

    public static void main(String[] args) {
        new StudentGradeTracker();
    }
}