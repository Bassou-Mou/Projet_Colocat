package login;
import java.io.*;
import java.util.*;

//Classe qui gère le stockage et l'accès aux colocations
public class ColocationDatabase {
    private static final String FICHIER = "colocation.ser";  //Le fichier où les données sont stockées
    private static Map<String, Colocation> colocations = new HashMap<>(); //Stockage des colocations
    
    static {
        chargerDepuisFichier(); //Récupérer les données chargées dans le fichier
    }
    
    public static Colocation getColocation(String id) {
        return colocations.get(id);
    }
    
    //Ajouter la colocation à la base de données si elle n'y existe pas
    public static void enregistrer(Colocation colocation) {
        colocations.putIfAbsent(colocation.getId(), colocation); 
    }
    
    //Sauvegarder les colocations dans le fichier
    public static void sauvegarder() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FICHIER))) {
            out.writeObject(colocations);
        } catch (IOException e) {
            e.printStackTrace(); 
        }
    }
    
    //Accéder aux données contenues dans le fichier 
    @SuppressWarnings("unchecked")
    public static void chargerDepuisFichier() {                                                  
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FICHIER))) {          
            colocations = (Map<String, Colocation>) in.readObject();           
            for (Colocation c : colocations.values()) {           
                for (Coloc coloc : c.getMembres()) {           
                    coloc.setColocation(c);     //Restaurer les liens colocataire->colocation     
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            colocations = new HashMap<>();
        }
    }
    
    public static Collection<Colocation> getToutesLesColocations() {
        return colocations.values();
    }
}
