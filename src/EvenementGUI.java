import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.swing.table.DefaultTableModel;
import evenements.Evenement;
import evenements.EvenementService;
import login.AuthService;

public class EvenementGUI extends JFrame {
    private AuthService authService;
    private EvenementService evenementService;
    
    private JTable tableEvenements;
    private DefaultTableModel tableModel;
    private JButton btnCreer, btnSupprimer, btnModifier, btnRetour;
    private JComboBox<String> filtreType;
    
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    
    public EvenementGUI(AuthService authService) {
        this.authService = authService;
        this.evenementService = new EvenementService();
        
        setTitle("Gestion des Événements - Colocation");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Création des composants
        initialiserComposants();
        
        // Remplir la table avec les données
        chargerEvenements();
        
        setVisible(true);
    }
    
    private void initialiserComposants() {
        // Panel principal avec BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Panel du haut avec le titre et les filtres
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel labelTitre = new JLabel("Événements de la colocation", SwingConstants.CENTER);
        labelTitre.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(labelTitre, BorderLayout.NORTH);
        
        // Panel de filtres
        JPanel filtrePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filtrePanel.add(new JLabel("Filtrer par type: "));
        
        String[] types = {"Tous", "REPAS", "SOIREE", "COURSES", "TACHE_MENAGERE"};
        filtreType = new JComboBox<>(types);
        filtreType.addActionListener(e -> chargerEvenements());
        filtrePanel.add(filtreType);
        
        topPanel.add(filtrePanel, BorderLayout.CENTER);
        mainPanel.add(topPanel, BorderLayout.NORTH);
        
        // Table des événements
        String[] colonnes = {"ID", "Titre", "Type", "Date début", "Date fin", "Créateur"};
        tableModel = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableEvenements = new JTable(tableModel);
        tableEvenements.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tableEvenements);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Panel des boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        btnCreer = new JButton("Créer un événement");
        btnCreer.addActionListener(e -> creerEvenement());
        
        btnModifier = new JButton("Modifier");
        btnModifier.addActionListener(e -> modifierEvenement());
        
        btnSupprimer = new JButton("Supprimer");
        btnSupprimer.addActionListener(e -> supprimerEvenement());
        
        btnRetour = new JButton("Retour");
        btnRetour.addActionListener(e -> dispose());
        
        buttonPanel.add(btnCreer);
        buttonPanel.add(btnModifier);
        buttonPanel.add(btnSupprimer);
        buttonPanel.add(btnRetour);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Ajout du panel principal à la frame
        add(mainPanel);
    }
    
    private void chargerEvenements() {
        // Vider la table
        tableModel.setRowCount(0);
        
        // Récupérer les événements
        java.util.List<Evenement> listeEvenements;;
        String typeFiltre = (String) filtreType.getSelectedItem();
        
        if ("Tous".equals(typeFiltre)) {
            listeEvenements = evenementService.getTousEvenements();
        } else {
            listeEvenements = evenementService.getEvenementsParType(typeFiltre);
        }
        
        // Remplir la table
        for (Evenement evt : listeEvenements) {
            Object[] ligne = {
                evt.getId(),
                evt.getTitre(),
                evt.getType(),
                dateFormat.format(evt.getDateDebut()),
                dateFormat.format(evt.getDateFin()),
                evt.getCreateur()
            };
            tableModel.addRow(ligne);
        }
    }
    
    private void creerEvenement() {
        JDialog dialog = new JDialog(this, "Créer un événement", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField titreField = new JTextField();
        JTextArea descriptionArea = new JTextArea(3, 20);
        JScrollPane descScrollPane = new JScrollPane(descriptionArea);
        
        JTextField dateDebutField = new JTextField();
        dateDebutField.setToolTipText("Format: dd/MM/yyyy HH:mm");
        
        JTextField dateFinField = new JTextField();
        dateFinField.setToolTipText("Format: dd/MM/yyyy HH:mm");
        
        String[] types = {"REPAS", "SOIREE", "COURSES", "TACHE_MENAGERE"};
        JComboBox<String> typeCombo = new JComboBox<>(types);
        
        formPanel.add(new JLabel("Titre:"));
        formPanel.add(titreField);
        formPanel.add(new JLabel("Type:"));
        formPanel.add(typeCombo);
        formPanel.add(new JLabel("Date début:"));
        formPanel.add(dateDebutField);
        formPanel.add(new JLabel("Date fin:"));
        formPanel.add(dateFinField);
        formPanel.add(new JLabel("Description:"));
        formPanel.add(descScrollPane);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton saveButton = new JButton("Enregistrer");
        JButton cancelButton = new JButton("Annuler");
        
        saveButton.addActionListener(e -> {
            try {
                String titre = titreField.getText();
                String description = descriptionArea.getText();
                Date dateDebut = dateFormat.parse(dateDebutField.getText());
                Date dateFin = dateFormat.parse(dateFinField.getText());
                String type = (String) typeCombo.getSelectedItem();
                
                if (titre.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Le titre est obligatoire", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                String createur = authService.getColocActuel().getIdentifiant();
                evenementService.creerEvenement(titre, description, dateDebut, dateFin, createur, type);
                
                chargerEvenements();
                dialog.dispose();
                
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(dialog, "Format de date invalide. Utilisez dd/MM/yyyy HH:mm", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void modifierEvenement() {
        int selectedRow = tableEvenements.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un événement à modifier", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int evenementId = (int) tableModel.getValueAt(selectedRow, 0);
        Evenement evt = evenementService.getEvenementParId(evenementId);
        
        if (evt == null) {
            JOptionPane.showMessageDialog(this, "Événement introuvable", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Vérification que l'utilisateur est le créateur de l'événement
        if (!evt.getCreateur().equals(authService.getColocActuel().getIdentifiant())) {
            JOptionPane.showMessageDialog(this, "Vous ne pouvez modifier que vos propres événements", "Accès refusé", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JDialog dialog = new JDialog(this, "Modifier un événement", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField titreField = new JTextField(evt.getTitre());
        JTextArea descriptionArea = new JTextArea(evt.getDescription(), 3, 20);
        JScrollPane descScrollPane = new JScrollPane(descriptionArea);
        
        JTextField dateDebutField = new JTextField(dateFormat.format(evt.getDateDebut()));
        dateDebutField.setToolTipText("Format: dd/MM/yyyy HH:mm");
        
        JTextField dateFinField = new JTextField(dateFormat.format(evt.getDateFin()));
        dateFinField.setToolTipText("Format: dd/MM/yyyy HH:mm");
        
        String[] types = {"REPAS", "SOIREE", "COURSES", "TACHE_MENAGERE"};
        JComboBox<String> typeCombo = new JComboBox<>(types);
        typeCombo.setSelectedItem(evt.getType());
        
        formPanel.add(new JLabel("Titre:"));
        formPanel.add(titreField);
        formPanel.add(new JLabel("Type:"));
        formPanel.add(typeCombo);
        formPanel.add(new JLabel("Date début:"));
        formPanel.add(dateDebutField);
        formPanel.add(new JLabel("Date fin:"));
        formPanel.add(dateFinField);
        formPanel.add(new JLabel("Description:"));
        formPanel.add(descScrollPane);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton saveButton = new JButton("Enregistrer");
        JButton cancelButton = new JButton("Annuler");
        
        saveButton.addActionListener(e -> {
            try {
                String titre = titreField.getText();
                String description = descriptionArea.getText();
                Date dateDebut = dateFormat.parse(dateDebutField.getText());
                Date dateFin = dateFormat.parse(dateFinField.getText());
                String type = (String) typeCombo.getSelectedItem();
                
                if (titre.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Le titre est obligatoire", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                evenementService.modifierEvenement(evenementId, titre, description, dateDebut, dateFin, type);
                
                chargerEvenements();
                dialog.dispose();
                
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(dialog, "Format de date invalide. Utilisez dd/MM/yyyy HH:mm", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        cancelButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void supprimerEvenement() {
        int selectedRow = tableEvenements.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un événement à supprimer", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int evenementId = (int) tableModel.getValueAt(selectedRow, 0);
        Evenement evt = evenementService.getEvenementParId(evenementId);
        
        if (evt == null) {
            JOptionPane.showMessageDialog(this, "Événement introuvable", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Vérification que l'utilisateur est le créateur de l'événement
        if (!evt.getCreateur().equals(authService.getColocActuel().getIdentifiant())) {
            JOptionPane.showMessageDialog(this, "Vous ne pouvez supprimer que vos propres événements", "Accès refusé", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmation = JOptionPane.showConfirmDialog(this, 
                "Êtes-vous sûr de vouloir supprimer cet événement ?", 
                "Confirmation de suppression", 
                JOptionPane.YES_NO_OPTION);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            evenementService.supprimerEvenement(evenementId);
            chargerEvenements();
        }
    }
    
    public static void main(String[] args) {
        // Pour test uniquement
        SwingUtilities.invokeLater(() -> {
            AuthService authService = new AuthService();
            authService.login("admin", "admin123");
            new EvenementGUI(authService);
        });
    }
}
