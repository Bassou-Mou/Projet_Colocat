package gestiondepenses;
import java.util.*;
import login.Coloc;

public  class GestionnaireDepenses {
    
    // Créer une nouvelle Depense
    public static void ajouterDepense(Colocation colocation , String description, double montant, 
                               String categorie, String idPayeur) {
        String idDepense = UUID.randomUUID().toString(); // Generation d'un id aleatoire automatiquement 
        Depense nouvelleDepense = new Depense(idDepense, description, montant, categorie, idPayeur, new Date());//nouvelle depense 
       	Colocation.getDepense.add(nouvelleDepense);
       	ColocationDatabase.sauvegarder();
    }

    // Récupérer toutes les Depenses d'une colocation
    public static List<Depense> getDepenseParColocation(Colocation colocation) {
        return colocation.getDepense;
    }

    // Regler une depense
    public static boolean  reglerDepense(Colocation colocation , String idDepense) {
        for(Depense d : Colocation.getDepense()) {
        	if(d.getId().equals(idDepense)) {
        		d.setReglee(true);
        		ColocationDatabase.sauvegarder();
        		return true;
        	} 
        	return false;
    }
    }

    // Calculer   chaque membre doit dans sa colocation
    //public static Map<String, Double> calculerSoldes(String idColoc) {
      ///  Map<String, Double> soldes = new HashMap<>();
      //  List<String> membres = membresParColocation.get(idColoc);
       // List<Depense> Depenses = DepensesParColocation.get(idColoc);
        // Initialiser les soldes
        //membres.forEach(m -> soldes.put(m, 0.0));

        // Calculer les soldes
        //for (Depense Depense : Depenses) {
          //  if (!Depense.estReglee()) {
            //    double part = Depense.getMontant() / membres.size();
                // Le payeur a payé tout le montant, donc on lui crédite (montant - sa part)
              //  soldes.put(Depense.getPayePar(), 
                //          soldes.get(Depense.getPayePar()) + (Depense.getMontant() - part));
                
                // Les autres membres doivent leur part
                //for (String membre : membres) {
                  //  if (!membre.equals(Depense.getPayePar())) {
                    //    soldes.put(membre, soldes.get(membre) - part);
                    //}
                //}
            //}
        //}

       // return soldes;
    //}

    // Récupérer les Depenses par categorie
    //public Map<String, Double> obtenirDepensesParcategorie(String idColoc) {
      //  Map<String, Double> parcategorie = new HashMap<>();
        //DepensesParColocation.get(idColoc).forEach(Depense -> {
          //  parcategorie.merge(Depense.getCategorie(), Depense.getMontant(), Double::sum);
        //});
    //    return parcategorie;
    //}
    
}

