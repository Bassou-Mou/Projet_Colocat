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
            colocActuel = userData.trouverIdentifiant(identifiant);
        }
        return authenticated;
    }

    public void logout() {
        colocActuel = null;
    }

    public Coloc getColocActuel() {
        return colocActuel;
    }

    public boolean enregistrer(String ident, String password) {
        if (userData.trouverIdentifiant(ident) != null) {
            return false; // L'utilisateur existe déjà
        }

        Coloc nouveauColoc = new Coloc(ident, password);
        userData.ajouterColoc(nouveauColoc);
        return true;
    }
}