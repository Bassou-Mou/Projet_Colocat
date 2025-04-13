package login;
public class Coloc {
    private String identifiant;
    private String password;
    
    public Coloc(String identifiant, String password) {
        this.identifiant = identifiant;
        this.password = password;
        }

    public String getidentifiant() {
        return identifiant;
    }
    
    public void setidentifiant(String identifiant) {
        this.identifiant = identifiant;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}
