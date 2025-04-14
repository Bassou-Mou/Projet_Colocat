package login;

import java.util.HashMap;
import java.util.Map;

public class UserData {
    // Simulation d'une base de données avec une Map
    private static Map<String, Coloc> colocataires = new HashMap<>();

    static {
        colocataires.put("admin", new Coloc("admin", "admin123"));
        colocataires.put("user", new Coloc("user", "user123"));
    }

    public Coloc trouverIdentifiant(String identifiant) {
        return colocataires.get(identifiant);
    }

    public boolean authentifier(String identifiant, String password) {
        Coloc coloc = trouverIdentifiant(identifiant);
        if (coloc == null) {
            return false;
        }
        return coloc.getPassword().equals(password);
    }

    public void ajouterColoc(Coloc coloc) {
        colocataires.put(coloc.getIdentifiant(), coloc);
    }
}