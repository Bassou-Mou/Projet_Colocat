package login;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.UUID;
import java.util.Date;

public class GestionnaireDepenses {
    
    // Créer une nouvelle Depense
    public static void ajouterDepense(Colocation colocation, String description, double montant,String categorie, String idPayeur) {
        String idDepense = UUID.randomUUID().toString(); // Génération d'un id aleatoire automatiquement 
        
        Depense nouvelleDepense = new Depense(idDepense, description, montant, categorie, idPayeur, new Date());//nouvelle depense 
        
        colocation.getDepenses().add(nouvelleDepense);
        ColocationDatabase.sauvegarder(); //Sauvegarder la dépense dans la base de données ColocationDatabase
    }

    // Récupérer toutes les Depenses d'une colocation
    public static List<Depense> getDepensesParColocation(Colocation colocation) {
        return colocation.getDepenses();
    }


    // Régler une depense
    public static boolean reglerDepense(Colocation colocation, String idDepense) {
        for(Depense d : colocation.getDepenses()) {
            if(d.getId().equals(idDepense)) { //Vérifier que la dépense à régler est la bonne
                d.setReglee(true);
                ColocationDatabase.sauvegarder();
                return true;
            }
        }
        return false; //La dépense n'est pas réglée si elle n'existe pas 
    }


    // Calculer ce que chaque membre doit dans sa colocation
    public static Map<String, Double> calculerSoldes(Colocation colocation) {
        Map<String, Double> soldes = new HashMap<>(); //Collection pour stocker l'id du colocataire et le solde correspondant
        List<Coloc> membres = colocation.getMembres();
        List<Depense> depenses = colocation.getDepenses();
        // Initialiser les soldes
        for (Coloc membre : membres) {
            soldes.put(membre.getIdentifiant(), 0.0);
        }
        // Calculer les soldes
        for (Depense depense : depenses) {
            if (!depense.estReglee()) {
                double part = depense.getMontant() / membres.size();
                // Le payeur a payé tout le montant, donc on lui crédite (montant - sa part)
                soldes.put(depense.getIdPayeur(), soldes.get(depense.getIdPayeur()) + (depense.getMontant() - part));
                
                // Les autres membres doivent leur part
                for (Coloc membre : membres) {
                    if (!membre.getIdentifiant().equals(depense.getIdPayeur())) {
                        soldes.put(membre.getIdentifiant(), soldes.get(membre.getIdentifiant()) - part);
                    }
                }
            }
        }

        return soldes;
    }

    // Récupérer les Depenses par categorie
    public static Map<String, Double> obtenirDepensesParCategorie(Colocation colocation) {
        Map<String, Double> parCategorie = new HashMap<>(); //Pour stocker la catégorie et la valeur associée (la somme des montants correspondante)
        for (Depense depense : colocation.getDepenses()) {
            String categorie = depense.getCategorie();
            double montant = depense.getMontant();
            if (parCategorie.containsKey(categorie)) {
                parCategorie.put(categorie, parCategorie.get(categorie) + montant); //Si la catégorie existe, on y ajoute le montant de depense
            } else {
                parCategorie.put(categorie, montant); //Sinon, elle est ajoutée avec le montant correspondant
            }
        }
        return parCategorie;
    }
}
