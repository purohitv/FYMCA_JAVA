package normal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdmissionEnquiryForm extends JFrame {

    private static final long serialVersionUID = 1L;
	// Declare GUI Components
    private JTextField nameField, phoneField, emailField, percentageField;
    private JTextArea addressArea;
    private JRadioButton maleRadio, femaleRadio, otherRadio;
    private JComboBox<String> categoryBox, boardBox, courseBox;
    private JButton submitButton, clearButton;

    public AdmissionEnquiryForm() {
        // 1. Set up the Main Frame
        setTitle("College Admission Enquiry Form");
        setSize(450, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Use a JPanel with a GridLayout for organized alignment
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(12, 2, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 2. Initialize Components
        
        // Name
        mainPanel.add(new JLabel("Full Name:"));
        nameField = new JTextField();
        mainPanel.add(nameField);

        // Phone Number
        mainPanel.add(new JLabel("Mobile Number (+91):"));
        phoneField = new JTextField();
        mainPanel.add(phoneField);

        // Email
        mainPanel.add(new JLabel("Email ID:"));
        emailField = new JTextField();
        mainPanel.add(emailField);

        // Gender (Radio Buttons)
        mainPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        otherRadio = new JRadioButton("Other");
        
        // Group radio buttons so only one can be selected at a time
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(otherRadio);
        
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        genderPanel.add(otherRadio);
        mainPanel.add(genderPanel);

        // Category (Dropdown)
        mainPanel.add(new JLabel("Category:"));
        String[] categories = {"General", "OBC", "SC", "ST", "EWS"};
        categoryBox = new JComboBox<>(categories);
        mainPanel.add(categoryBox);

        // 12th Board (Dropdown)
        mainPanel.add(new JLabel("12th Board:"));
        String[] boards = {"State Board", "CBSE", "ICSE", "Other"};
        boardBox = new JComboBox<>(boards);
        mainPanel.add(boardBox);

        // 12th Percentage
        mainPanel.add(new JLabel("12th Percentage (%):"));
        percentageField = new JTextField();
        mainPanel.add(percentageField);

        // Interested Course (Dropdown)
        mainPanel.add(new JLabel("Interested Course:"));
        String[] courses = {"B.Tech / B.E.", "BCA", "BBA", "B.Sc", "B.Com", "B.A."};
        courseBox = new JComboBox<>(courses);
        mainPanel.add(courseBox);

        // Address (Text Area)
        mainPanel.add(new JLabel("Residential Address:"));
        addressArea = new JTextArea(3, 20);
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        JScrollPane addressScroll = new JScrollPane(addressArea); // Add scrollbar just in case
        mainPanel.add(addressScroll);

        // Empty row for spacing
        mainPanel.add(new JLabel(""));
        mainPanel.add(new JLabel(""));

        // Buttons
        submitButton = new JButton("Submit Enquiry");
        clearButton = new JButton("Clear Form");

        mainPanel.add(submitButton);
        mainPanel.add(clearButton);

        // Add main panel to frame
        add(mainPanel);

        // 3. Add Event Listeners for Buttons
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitForm();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
    }

    // Method to handle form submission
    private void submitForm() {
        // Basic validation: Check if name is empty
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your name.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Show success message
        String successMessage = "Thank you, " + nameField.getText() + "!\n"
                + "Your enquiry for " + courseBox.getSelectedItem() + " has been recorded.\n"
                + "Our admission counselor will contact you at " + phoneField.getText() + ".";
        
        JOptionPane.showMessageDialog(this, successMessage, "Enquiry Submitted", JOptionPane.INFORMATION_MESSAGE);
        clearForm(); // Clear the form after successful submission
    }

    // Method to clear all fields
    private void clearForm() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        percentageField.setText("");
        addressArea.setText("");
        
        // Reset selections
        categoryBox.setSelectedIndex(0);
        boardBox.setSelectedIndex(0);
        courseBox.setSelectedIndex(0);
        
        // Clear radio buttons
        maleRadio.setSelected(false);
        femaleRadio.setSelected(false);
        otherRadio.setSelected(false);
    }

    // Main method to run the application
    public static void main(String[] args) {
        // Run the GUI creation on the Event Dispatch Thread (EDT) for thread safety
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AdmissionEnquiryForm().setVisible(true);
            }
        });
    }
}