package gestiondepenses;
import java.util.*;
import login.Coloc;

public class Colocation {
    private String id;
    private List<Coloc> membres;
    private List<Depense> depenses;

    public Colocation(String id){
        this.id = id;
        this.membres = new ArrayList<>();
        this.depenses = new ArrayList<>();
    }

    public String getId() {
        return this.id;
    }

    public List<String> getMembres() {
        return this.membres;
    }
    public void ajouterMembre(Coloc Membre ) {
        for(Coloc c : membres) {
            if(c.getIdentifiant().equals(Membre.getIdentifiant())) {
                return;
            }
            }
        this.membres.add(Membre);
        Membre.setColocation(this);
        ColocationDatabase.sauvegarder();
        }
        
        public List<Depense> getDepense() {
        return this.depenses;
    }
     
    }

    
