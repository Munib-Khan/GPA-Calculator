import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GPACalculatorGUI extends JFrame implements ActionListener {
    // gpaPanel will be used to contain the classPanel
    // classPanel will be used to store the classes
    private JPanel gpaPanel, classPanel;

    // This dialog will appear when the calculate button is pressed
    private JDialog gpaDialog;

    private ArrayList<CourseEntry> classComponents;

    private CalculateGPA calculateGPA;

    public GPACalculatorGUI() {
        super("GPA Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        calculateGPA = new CalculateGPA();

        classComponents = new ArrayList<>();


        addGuiComponents();

    }
    public void addGuiComponents() {
        // Display the title of the GUI
        JLabel titleLabel = new JLabel("GPA Calculator");
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 30));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBounds(100, 5, 300, 65);


        gpaPanel = new JPanel();
        gpaPanel.setLayout(new BorderLayout());

        classPanel = new JPanel();
        classPanel.setLayout(new BoxLayout(classPanel, BoxLayout.Y_AXIS));
        gpaPanel.add(classPanel, BorderLayout.NORTH);

        // Add scrolling functionality to the panel
        JScrollPane scrollPane = new JScrollPane(gpaPanel);
        scrollPane.setBounds(5, 70, 480, 450);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Add class button
        JButton addClassButton = new JButton("Add Class");
        addClassButton.setForeground(Color.BLUE);
        addClassButton.setBounds(175, 550, 150, 25);
        addClassButton.addActionListener(this);

        // Clear button to remove all text
        JButton clearButton = new JButton("Clear");
        clearButton.setForeground(Color.RED);
        clearButton.setBounds(300, 600, 100, 50);
        clearButton.addActionListener(this);

        // Calculate button to calculate GPA
        JButton calculateButton = new JButton("Calculate");
        calculateButton.setForeground(Color.GREEN);
        calculateButton.setBounds(100, 600, 100, 50);
        calculateButton.addActionListener(this);


        // Add all components
        add(titleLabel);
        add(scrollPane);
        add(addClassButton);
        add(clearButton);
        add(calculateButton);


    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.equals("Add Class")) {
            // Add a new class component
            CourseEntry courseEntry = new CourseEntry();
            classComponents.add(courseEntry);
            classPanel.add(courseEntry);

            courseEntry.getCourseName();
            repaint();
            revalidate();




        }
        // Clear everything if the clear button is pressed
        else if (command.equals("Clear")) {
            classPanel.removeAll();
            repaint();
            revalidate();
        }
        else if (command.equals("Calculate")) {
            double gpa = calculateGPA.calculateGpa(classComponents);
            showGPADialog(gpa);



        }

    }

    public void showGPADialog(double gpa) {
        gpaDialog = new JDialog(this, "GPA");
        gpaDialog.setLocationRelativeTo(this);
        gpaDialog.setResizable(false);
        gpaDialog.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        gpaDialog.setBounds(630, 300, 200, 200);

        String formattedGPA = String.format("%.2f", gpa);

        JLabel gpaMessageLabel = new JLabel("Your GPA is: " + formattedGPA);
        gpaMessageLabel.setSize(200, 200);
        gpaDialog.add(gpaMessageLabel);
        gpaDialog.setVisible(true);
    }

}
