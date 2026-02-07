import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.HashMap;

public class SwingApp extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private HashMap<String, String> users = new HashMap<>();
    private final File userFile = new File("users.txt");

    public SwingApp() {
        loadUsers();
        initUI();
    }

    private void initUI() {
        setTitle("Secure Login System");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 30, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel title = new JLabel("Secure Login System");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(Color.LIGHT_GRAY);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.LIGHT_GRAY);

        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);

        JButton registerBtn = new JButton("Register");
        JButton loginBtn = new JButton("Login");

        registerBtn.setBackground(new Color(52, 152, 219));
        registerBtn.setForeground(Color.WHITE);

        loginBtn.setBackground(new Color(46, 204, 113));
        loginBtn.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        panel.add(userLabel, gbc);

        gbc.gridx = 1;
        panel.add(usernameField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(passLabel, gbc);

        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(registerBtn, gbc);

        gbc.gridx = 1;
        panel.add(loginBtn, gbc);

        registerBtn.addActionListener(e -> register());
        loginBtn.addActionListener(e -> login());

        add(panel);
    }

    private void register() {
        String user = usernameField.getText();
        String pass = new String(passwordField.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields");
            return;
        }

        if (users.containsKey(user)) {
            JOptionPane.showMessageDialog(this, "User already exists");
            return;
        }

        users.put(user, pass);
        saveUsers();
        JOptionPane.showMessageDialog(this, "Registered successfully");
    }

    private void login() {
        String user = usernameField.getText();
        String pass = new String(passwordField.getPassword());

        if (users.containsKey(user) && users.get(user).equals(pass)) {
            JOptionPane.showMessageDialog(this, "Login successful");
            showDashboard(user);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials");
        }
    }

    private void showDashboard(String user) {
        JFrame dash = new JFrame("Dashboard");
        dash.setSize(400, 200);
        dash.setLocationRelativeTo(null);

        JLabel label = new JLabel("Welcome, " + user, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 18));

        dash.add(label);
        dash.setVisible(true);
    }

    private void loadUsers() {
        if (!userFile.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(userFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    users.put(parts[0], parts[1]);
                }
            }
        } catch (IOException ignored) {}
    }

    private void saveUsers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(userFile))) {
            for (var entry : users.entrySet()) {
                bw.write(entry.getKey() + ":" + entry.getValue());
                bw.newLine();
            }
        } catch (IOException ignored) {}
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingApp().setVisible(true));
    }
}


