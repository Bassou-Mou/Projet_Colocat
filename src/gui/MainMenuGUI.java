import javax.swing.*;
import java.awt.*;
import login.AuthService;

public class MainMenuGUI extends JFrame {
    private AuthService authService;
    
    public MainMenuGUI(AuthService authService) {
        this.authService = authService;
        
        setTitle("Menu Principal - Colocation");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Panel de bienvenue
        JPanel welcomePanel = new JPanel();
        JLabel welcomeLabel = new JLabel("Bienvenue, " + authService.getColocActuel().getIdentifiant() + " !");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomePanel.add(welcomeLabel);
        mainPanel.add(welcomePanel, BorderLayout.NORTH);
        
        // Panel des boutons de menu
        JPanel menuPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        
        JButton btnDepenses = new JButton("Gestion des Dépenses");
        JButton btnEvenements = new JButton("Gestion des Événements");
        JButton btnIncidents = new JButton("Gestion des Incidents");
        JButton btnDeconnexion = new JButton("Déconnexion");
        
        // Style des boutons
        Font buttonFont = new Font("Arial", Font.BOLD, 14);
        btnDepenses.setFont(buttonFont);
        btnEvenements.setFont(buttonFont);
        btnIncidents.setFont(buttonFont);
        btnDeconnexion.setFont(buttonFont);
        
        // Ajouter les actions
        btnDepenses.addActionListener(e -> ouvrirGestionDepenses());
        btnEvenements.addActionListener(e -> ouvrirGestionEvenements());
        btnIncidents.addActionListener(e -> ouvrirGestionIncidents());
        btnDeconnexion.addActionListener(e -> deconnexion());
        
        menuPanel.add(btnDepenses);
        menuPanel.add(btnEvenements);
        menuPanel.add(btnIncidents);
        menuPanel.add(btnDeconnexion);
        
        mainPanel.add(menuPanel, BorderLayout.CENTER);
        
        // Pied de page (Footer)
        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new BoxLayout(footerPanel, BoxLayout.Y_AXIS)); // disposition verticale

        JLabel titreLabel = new JLabel("ColoCat");
        titreLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // centrage horizontal
        JLabel soustitreLabel = new JLabel("Plateforme de Gestion des Colocations");
        soustitreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        footerPanel.add(titreLabel);
        footerPanel.add(soustitreLabel);

        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }
    
    private void ouvrirGestionDepenses() {
        // À implémenter
        JOptionPane.showMessageDialog(this, "Fonctionnalité en cours de développement", "Information", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void ouvrirGestionEvenements() {
        new EvenementGUI(authService);
    }
    
    private void ouvrirGestionIncidents() {
        // À implémenter
        JOptionPane.showMessageDialog(this, "Fonctionnalité en cours de développement", "Information", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void deconnexion() {
        authService.logout();
        dispose();
        new AuthGUI();
    }
    
    public static void main(String[] args) {
        // Pour test uniquement
        SwingUtilities.invokeLater(() -> {
            AuthService authService = new AuthService();
            authService.login("admin", "admin123");
            new MainMenuGUI(authService);
        });
    }
}
