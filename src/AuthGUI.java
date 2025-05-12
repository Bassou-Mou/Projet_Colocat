import javax.swing.*;
import java.awt.*;
import login.AuthService;

public class AuthGUI extends JFrame {
    private AuthService authService = new AuthService();

    private JTextField identifiantField;
    private JPasswordField passwordField;
    private JLabel messageLabel;

    public AuthGUI() {
        setTitle("Connexion - Colocation");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 1, 5, 5));

        identifiantField = new JTextField();
        passwordField = new JPasswordField();
        messageLabel = new JLabel("", SwingConstants.CENTER);

        JButton loginButton = new JButton("Se connecter");
        JButton registerButton = new JButton("S'enregistrer");

        loginButton.addActionListener(e -> handleLogin());
        registerButton.addActionListener(e -> handleRegister());

        add(new JLabel("Identifiant :", SwingConstants.CENTER));
        add(identifiantField);
        add(new JLabel("Mot de passe :", SwingConstants.CENTER));
        add(passwordField);
        add(loginButton);
        add(registerButton);
        add(messageLabel);

        setVisible(true);
    }

    private void handleLogin() {
        String ident = identifiantField.getText();
        String pass = new String(passwordField.getPassword());

        if (authService.login(ident, pass)) {
            messageLabel.setText("✅ Connexion réussie !");
            // Ouvrir le menu principal
            SwingUtilities.invokeLater(() -> {
                dispose();
                new MainMenuGUI(authService);
            });
        } else {
            messageLabel.setText("❌ Identifiants incorrects.");
        }
    }

    private void handleRegister() {
        String ident = identifiantField.getText();
        String pass = new String(passwordField.getPassword());

        if (authService.enregistrer(ident, pass)) {
            messageLabel.setText("🟢 Inscription réussie !");
        } else {
            messageLabel.setText("⚠️ Identifiant déjà utilisé.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AuthGUI::new);
    }
}
