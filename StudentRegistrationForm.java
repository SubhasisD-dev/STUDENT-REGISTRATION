import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentRegistrationForm extends JFrame implements ActionListener {
    // Form components
    private JTextField nameField, emailField, phoneField, addressField;
    private JRadioButton maleRadio, femaleRadio;
    private JComboBox<String> courseCombo;
    private JTextArea outputArea;
    private JButton registerButton, clearButton, viewButton;
    
    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "1amGOINGTOBEKINGOFPIRATES!";
    
    public StudentRegistrationForm() {
        initializeComponents();
        setupLayout();
        setupDatabase();
    }
    
    private void initializeComponents() {
        setTitle("Student Registration Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        
        // Initialize form fields
        nameField = new JTextField(20);
        emailField = new JTextField(20);
        phoneField = new JTextField(20);
        addressField = new JTextField(20);
        
        // Gender radio buttons
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        maleRadio.setSelected(true);
        
        // Course dropdown
        String[] courses = {"Computer Science", "Electrical Engineering", "Mechanical Engineering", "Business Administration", "Medicine"};
        courseCombo = new JComboBox<>(courses);
        
        // Buttons
        registerButton = new JButton("Register");
        clearButton = new JButton("Clear");
        viewButton = new JButton("View All Students");
        
        // Output area
        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);
        
        // Add action listeners
        registerButton.addActionListener(this);
        clearButton.addActionListener(this);
        viewButton.addActionListener(this);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Input panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Name
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(nameField, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(emailField, gbc);
        
        // Phone
        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(phoneField, gbc);
        
        // Gender
        gbc.gridx = 0; gbc.gridy = 3;
        inputPanel.add(new JLabel("Gender:"), gbc);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        gbc.gridx = 1;
        inputPanel.add(genderPanel, gbc);
        
        // Address
        gbc.gridx = 0; gbc.gridy = 4;
        inputPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(addressField, gbc);
        
        // Course
        gbc.gridx = 0; gbc.gridy = 5;
        inputPanel.add(new JLabel("Course:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(courseCombo, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(registerButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(viewButton);
        
        // Output panel with scroll
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Output"));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        outputPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Add components to frame
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(outputPanel, BorderLayout.SOUTH);
    }
    
    private void setupDatabase() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            
            String createTableSQL = "CREATE TABLE IF NOT EXISTS students (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "email VARCHAR(100) NOT NULL, " +
                    "phone VARCHAR(20), " +
                    "gender VARCHAR(10), " +
                    "address VARCHAR(200), " +
                    "course VARCHAR(100))";
            
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(createTableSQL);
            stmt.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database setup error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean validateInputs() {
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter student name", "Validation Error", JOptionPane.ERROR_MESSAGE);
            nameField.requestFocus();
            return false;
        }
        
        if (emailField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter email address", "Validation Error", JOptionPane.ERROR_MESSAGE);
            emailField.requestFocus();
            return false;
        }
        
        if (!isValidEmail(emailField.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address", "Validation Error", JOptionPane.ERROR_MESSAGE);
            emailField.requestFocus();
            return false;
        }
        
        if (phoneField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter phone number", "Validation Error", JOptionPane.ERROR_MESSAGE);
            phoneField.requestFocus();
            return false;
        }
        
        if (addressField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter address", "Validation Error", JOptionPane.ERROR_MESSAGE);
            addressField.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
    
    private void registerStudent() {
        if (!validateInputs()) {
            return;
        }
        
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            
            String insertSQL = "INSERT INTO students (name, email, phone, gender, address, course) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(insertSQL);
            
            pstmt.setString(1, nameField.getText().trim());
            pstmt.setString(2, emailField.getText().trim());
            pstmt.setString(3, phoneField.getText().trim());
            pstmt.setString(4, maleRadio.isSelected() ? "Male" : "Female");
            pstmt.setString(5, addressField.getText().trim());
            pstmt.setString(6, courseCombo.getSelectedItem().toString());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                outputArea.append("Student registered successfully!\n");
                clearForm();
            } else {
                outputArea.append("Failed to register student.\n");
            }
            
            pstmt.close();
            conn.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void viewAllStudents() {
        outputArea.setText("");
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            
            outputArea.append("ID\tName\t\tEmail\t\t\tPhone\t\tGender\tCourse\n");
            outputArea.append("------------------------------------------------------------------------------------------------------------------------\n");
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String phone = rs.getString("phone");
                String gender = rs.getString("gender");
                String course = rs.getString("course");
                
                String line = String.format("%d\t%-15s\t%-25s\t%-15s\t%-6s\t%s\n", 
                                          id, name, email, phone, gender, course);
                outputArea.append(line);
            }
            
            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        addressField.setText("");
        maleRadio.setSelected(true);
        courseCombo.setSelectedIndex(0);
        nameField.requestFocus();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            registerStudent();
        } else if (e.getSource() == clearButton) {
            clearForm();
        } else if (e.getSource() == viewButton) {
            viewAllStudents();
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new StudentRegistrationForm().setVisible(true);
        });
    }
}