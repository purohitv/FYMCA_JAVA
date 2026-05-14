package normal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Vector;

public class DatabaseGUI extends JFrame {

    private static final long serialVersionUID = 1L;
	// ==========================================
    // MySQL DATABASE CONFIGURATION
    // Change these if your setup is different!
    // ==========================================
    private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String USER = "root";       // Default MySQL username
    private static final String PASS = "root";           // Leave empty if using XAMPP/WAMP

    // GUI Components
    private JTextArea queryInput;
    private JButton executeButton;
    private JTable resultTable;
    private JTextArea statusConsole;

    public DatabaseGUI() {
        // 1. Setup the Main Window
        setTitle("SQL Query Executor (MySQL)");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 2. Top Panel (Query Input & Button)
        JPanel topPanel = new JPanel(new BorderLayout());
        queryInput = new JTextArea(4, 50);
        queryInput.setText("CREATE TABLE IF NOT EXISTS employees (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(50), salary DOUBLE);");
        queryInput.setFont(new Font("Monospaced", Font.PLAIN, 14));
        
        executeButton = new JButton("Execute SQL");
        executeButton.setFont(new Font("Arial", Font.BOLD, 14));

        topPanel.add(new JScrollPane(queryInput), BorderLayout.CENTER);
        topPanel.add(executeButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // 3. Center Panel (Table for SELECT results)
        resultTable = new JTable();
        add(new JScrollPane(resultTable), BorderLayout.CENTER);

        // 4. Bottom Panel (Status messages)
        statusConsole = new JTextArea(3, 50);
        statusConsole.setEditable(false);
        statusConsole.setForeground(Color.BLUE);
        add(new JScrollPane(statusConsole), BorderLayout.SOUTH);

        // 5. Button Click Event
        executeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String sql = queryInput.getText().trim();
                if (!sql.isEmpty()) {
                    executeSQL(sql);
                }
            }
        });
    }

    // Method to execute the SQL Query
    private void executeSQL(String sql) {
        // Notice we now pass USER and PASS to the getConnection method
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            boolean isResultSet = stmt.execute(sql);

            if (isResultSet) {
                ResultSet rs = stmt.getResultSet();
                resultTable.setModel(buildTableModel(rs));
                statusConsole.setText("SELECT query executed successfully. Data loaded.");
                statusConsole.setForeground(new Color(0, 128, 0)); 
            } else {
                int rowsAffected = stmt.getUpdateCount();
                resultTable.setModel(new DefaultTableModel()); 
                statusConsole.setText("Query executed successfully. Rows affected: " + rowsAffected);
                statusConsole.setForeground(new Color(0, 128, 0)); 
            }

        } catch (SQLException ex) {
            statusConsole.setText("Database Error: " + ex.getMessage() + "\n(Check if MySQL is running and credentials are correct)");
            statusConsole.setForeground(Color.RED);
        }
    }

    // Helper method to convert Database ResultSet into a JTable format
    private static DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();

        Vector<String> columnNames = new Vector<>();
        int columnCount = metaData.getColumnCount();
        for (int column = 1; column <= columnCount; column++) {
            columnNames.add(metaData.getColumnName(column));
        }

        Vector<Vector<Object>> data = new Vector<>();
        while (rs.next()) {
            Vector<Object> vector = new Vector<>();
            for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                vector.add(rs.getObject(columnIndex));
            }
            data.add(vector);
        }

        return new DefaultTableModel(data, columnNames);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new DatabaseGUI().setVisible(true);
            }
        });
    }
}