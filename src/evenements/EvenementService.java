package evenements;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class EvenementService {
    private static int compteurId = 1; // on l'utilise pour créer des identifiants
                                       // uniques des événements
    private List<Evenement> evenements;
    
    public EvenementService() {
        this.evenements = new ArrayList<>();
        // Ajouter quelques événements de test
        ajouterEvenementTest();
    }
    
    private void ajouterEvenementTest() {
        // Événements de test pour démonstration
        Date maintenant = new Date();
        Date demain = new Date(maintenant.getTime() + 86400000); // +24h
        Date aprèsDemain = new Date(maintenant.getTime() + 172800000); // +48h
        
        creerEvenement("Repas partagé", "Repas italien préparé par Marie", maintenant, demain, "admin", "REPAS");
        creerEvenement("Nettoyage salon", "Grand ménage du salon et de la cuisine", demain, aprèsDemain, "user", "TACHE_MENAGERE");
        creerEvenement("Soirée jeux", "Soirée jeux de société, chacun apporte une boisson", aprèsDemain, new Date(aprèsDemain.getTime() + 18000000), "admin", "SOIREE");
    }
    
    public Evenement creerEvenement(String titre, String description, Date dateDebut, Date dateFin, String createur, String type) {
        Evenement nouvelEvenement = new Evenement(compteurId++, titre, description, dateDebut, dateFin, createur, type);
        evenements.add(nouvelEvenement);
        return nouvelEvenement;
    }
    
    //Supprimer un événement s'il existe
    public boolean supprimerEvenement(int id) {
        for (int i = 0;i< evenements.size();i++) {
            if (evenements.get(i).getId() == id) {
                evenements.remove(i);
                return true;
            }
        }
        return false;
    }
    
    public List<Evenement> getTousEvenements() {
        return new ArrayList<>(evenements);
    }
    
    //Obtenir la liste d'événements d'un certain type
    public List<Evenement> getEvenementsParType(String type) {
        List<Evenement> resultat = new ArrayList<>();
        for (Evenement e : evenements) {
            if (e.getType().equals(type)) {
                resultat.add(e);
            }
        }
        return resultat;
    }
    
    //Obtenir la liste d'événements d'un créateur
    public List<Evenement> getEvenementsParCreateur(String createur) {
        List<Evenement> resultat = new ArrayList<>();
        for (Evenement e : evenements) {
            if (e.getCreateur().equals(createur)) {
                resultat.add(e);
            }
        }
        return resultat;
    }
    
    //Obtenir la liste des événements futurs
    public List<Evenement> getEvenementsFuturs() {
        List<Evenement> resultat = new ArrayList<>();
        Date maintenant = new Date();
        for (Evenement e : evenements) {
            if (e.getDateDebut().after(maintenant)) {
                resultat.add(e);
            }
        }
        return resultat;
    }
    
    //Obtenir l'évéénement par son id
    public Evenement getEvenementParId(int id) {
        for (Evenement e : evenements) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }
    
    public boolean modifierEvenement(int id, String titre, String description, Date dateDebut, Date dateFin, String type) {
        Evenement evenement = getEvenementParId(id);
        if (evenement != null) {
            evenement.setTitre(titre);
            evenement.setDescription(description);
            evenement.setDateDebut(dateDebut);
            evenement.setDateFin(dateFin);
            evenement.setType(type);
            return true;
        }
        return false;
    }
}
