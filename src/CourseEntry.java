import javax.swing.*;
import java.awt.*;

public class CourseEntry extends JPanel {
    private JTextField courseName;
    private JSpinner creditSpinner;
    private JComboBox<String> gradeComboBox;
    private Integer[] options = {1, 2, 3, 4, 5};
    private String[] grades = {
            "A+", "A", "A-",
            "B+", "B", "B-",
            "C+", "C", "C-",
            "D+", "D", "D-",
            "F"
    };

    // Getter methods
    public String getCourseName() {
        return courseName.getText();
    }
    public String getGrade() {
        return (String) gradeComboBox.getSelectedItem();
    }
    public int getCreditSpinner() {
        return (int) creditSpinner.getValue();

    }

    public CourseEntry() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

        // Field to enter classes
        courseName = new JTextField();
        courseName.setPreferredSize(new Dimension(150, 50));

        courseName.setFont(new Font("Dialog", Font.PLAIN, 20));

        // Field to enter credits
        creditSpinner = new JSpinner(new SpinnerListModel(options));
        creditSpinner.setPreferredSize(new Dimension(60, 50));

        // Combo Box (Dropdown) to select a grade
        gradeComboBox = new JComboBox<>(grades);
        gradeComboBox.setPreferredSize(new Dimension(70, 50));


        // Add components
        add(courseName);
        add(creditSpinner);
        add(gradeComboBox);
    }





}
