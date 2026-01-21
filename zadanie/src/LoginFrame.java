import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    JTextField loginField = new JTextField();
    JPasswordField passField = new JPasswordField();

    public LoginFrame() {
        setTitle("Logowanie");
        setSize(300, 200);
        setLayout(new GridLayout(3, 2));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Login:"));
        add(loginField);
        add(new JLabel("Hasło:"));
        add(passField);

        JButton loginBtn = new JButton("Zaloguj");
        add(new JLabel()); // pusty element
        add(loginBtn);

        loginBtn.addActionListener(e -> login());

        setVisible(true);
    }

    void login() {
        String l = loginField.getText();
        String p = new String(passField.getPassword());

        if (l.equals("admin") && p.equals("admin123")) {
            Session.login(l, "admin");
            new MainFrame();
            dispose();
        } else if (l.equals("user") && p.equals("user123")) {
            Session.login(l, "USER");
            new MainFrame();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Błędne dane logowania");
        }
    }
}
