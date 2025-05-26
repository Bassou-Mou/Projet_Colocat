package login;
import.util.List;
import.util.ArrayList;




public class Coloc implements Serializable {
    private static final long serialVersionUID = L;
    private String identifiant;
    private String password;
    private transient Colocation Colocation;
    
    

    public Coloc(String identifiant, String password,Colocation Colocation) {
        this.identifiant = identifiant;
        this.password = password;
        this.Colocation =Colocation;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public Colocation getColocation(){
    	return this.Colocation;
    }
    
    public void setColocation(Colocation colocation){
    	this.Colocation = colocation;
    	}   	
}
