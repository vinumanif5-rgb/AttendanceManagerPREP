package View;

import Model.Attendance;
import Model.Student;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AttendanceGUI extends JFrame implements ActionListener {

    private Attendance attendance;

    private JTextField nameField;
    private JComboBox<String> studentBox;
    private JTextArea outputArea;

    private JLabel sessionLabel;
    private JButton addButton, presentButton, absentButton, nextSessionButton;

    public AttendanceGUI() {

        attendance = new Attendance();

        setTitle("Student Attendance Manager");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // TOP PANEL
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        nameField = new JTextField(15);
        addButton = new JButton("Add Student");

        addButton.addActionListener(this);

        addPanel.add(new JLabel("Name:"));
        addPanel.add(nameField);
        addPanel.add(addButton);

        // CENTER PANEL
        JPanel actionPanel = new JPanel(new GridLayout(3, 1));

        studentBox = new JComboBox<>();

        presentButton = new JButton("Mark Present");
        absentButton = new JButton("Mark Absent");
        nextSessionButton = new JButton("Next Session");

        presentButton.addActionListener(this);
        absentButton.addActionListener(this);
        nextSessionButton.addActionListener(this);

        JPanel row1 = new JPanel();
        row1.add(new JLabel("Student:"));
        row1.add(studentBox);

        JPanel row2 = new JPanel();
        row2.add(presentButton);
        row2.add(absentButton);

        JPanel row3 = new JPanel();
        row3.add(nextSessionButton);

        actionPanel.add(row1);
        actionPanel.add(row2);
        actionPanel.add(row3);

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(new BorderLayout());

        sessionLabel = new JLabel("Session: 1");

        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);

        bottomPanel.add(sessionLabel, BorderLayout.NORTH);
        bottomPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        add(addPanel, BorderLayout.NORTH);
        add(actionPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {
            String name = nameField.getText().trim();

            if (!name.isEmpty()) {
                attendance.addStudent(new Student(name, 10, 10));
                studentBox.addItem(name);
                nameField.setText("");
            }
        }

        if (e.getSource() == presentButton) {
            outputArea.setText(attendance.getSummary());
        }

        if (e.getSource() == absentButton) {
            outputArea.setText(attendance.getSummary());
        }

        if (e.getSource() == nextSessionButton) {
            outputArea.setText(attendance.getSummary());
        }
    }

    public static void main(String[] args) {
        new AttendanceGUI();
    }
}