import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    JMenuItem sprzedaż = new JMenuItem("Sprzedaż");
    JMenuItem raporty = new JMenuItem("Raporty");
    JMenuItem users = new JMenuItem("Zarządzanie użytkownikami");

    JLabel status = new JLabel();

    public MainFrame() {
        setTitle("System Obsługi Sklepu");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar bar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        menu.add(sprzedaż);
        menu.add(raporty);
        menu.add(users);
        bar.add(menu);
        setJMenuBar(bar);

        status.setText("Zalogowano jako: " + Session.login +
                " | Rola: " + Session.role);
        add(status, BorderLayout.SOUTH);

        checkRole();

        setVisible(true);
    }

    void checkRole() {
        if (Session.role.equals("USER")) {
            users.setVisible(false);   // całkiem niewidoczne
            raporty.setEnabled(false); // wyszarzone
        }
    }
}
