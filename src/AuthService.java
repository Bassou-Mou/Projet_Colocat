package login;
public class AuthService {
    private UserData userData;
    private Coloc colocActuel;
    
    public AuthService() {
        userData = new UserData();
    }
    
    public boolean login(String identifiant, String password) {
        boolean authenticated = userData.authentifier(identifiant, password);
        if (authenticated) {
            identifiantactuel= userData.TrouverIdentifiant(identifiant);
        }
        return authenticated;
    }
    
    public void logout() {
        currentUser = null;
    }
    
    public Coloc getidentifiantActuel() {
        return colocActuel;
    }
    
    public boolean enregistrer(String ident, String password) {
        if (userData.TrouverIdentifiant(ident) != null) {
            return false; // L'utilisateur existe déjà
        }
        
        Identifiant nouveaucoloc = new Coloc(ident, password);
        userData.ajouterColoc(nouveaucoloc);
        return true;
    }
}
