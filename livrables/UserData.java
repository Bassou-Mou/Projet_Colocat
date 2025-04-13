package login;
import java.util.HashMap;
import java.util.Map;

public class UserData {
    // Simulation d'une base de données avec une Map
    private static Map<String, Coloc> colocataires = new HashMap<>();
    
    static {
        // Ajouter quelques utilisateurs pour les tests
        colocataires.put("admin", new Identifiant("admin", "admin123"));
        colocataires.put("user", new Identifiant("user", "user123", ));
    }
    
    public Identifiant TrouverIdentifiant(String identifiant) {
        return colocataires.get(identifiant);
    }
    
    public boolean authentifier(String identifiant, String password) {
        Coloc coloc = TrouverIdentifiant(identifiant);
        if (coloc == null) {
            return false;
        }
        return colocataires.getPassword().equals(password);
    }
    
    public void ajouterIdentifiant(User identifiant) {
        colocataires.put(colocataires.getIdentifiant(), identifiant);
    }
}
