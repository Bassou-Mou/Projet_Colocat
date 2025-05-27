package login;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;
import incidents.Incident;
import reservation.Reservation;

//La classe implémente Serializable pour qu'elle puisse etre sauvegardée
public class Colocation implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private List<Coloc> membres; //La liste des membres de la colocation
    private List<Depense> depenses; //La liste des dépenses de la colocation
    private List<Incident> incidents; //La liste des incidents de la colocation
    private List<Reservation> reservations; //La liste des réservations de la colocation

    public Colocation(String id) {
        this.id = id;
        this.membres = new ArrayList<>();
        this.depenses = new ArrayList<>();
        this.incidents = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public String getId() {
        return this.id;
    }

    public List<Coloc> getMembres() {
        return this.membres;
    }
    
    //Ajouter un membre à la colocation s'il n'y existe pas déjà, et sauvegarder cet ajout 
    public void ajouterMembre(Coloc membre) {
        for(Coloc c : membres) {
            if(c.getIdentifiant().equals(membre.getIdentifiant())) {
                return;
            }
        }
        this.membres.add(membre);
        membre.setColocation(this);
        ColocationDatabase.sauvegarder();
    }
        
    public List<Depense> getDepenses() {                                                                
  
        return this.depenses;
    }
    
    
    public List<Incident> getIncidents() {
        return this.incidents;
    }
    
    public void setIncidents(List<Incident> incidents) {
        this.incidents = incidents;
    }
    
    public List<Reservation> getReservations() {
        return this.reservations;
    }
    
    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }
}
