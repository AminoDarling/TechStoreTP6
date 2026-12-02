// Classe abstraite : une personne (parent de Administrateur et Client)
public abstract class Personne {
    private String nom;
    private String prenom;

    public Personne(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        }
    public String getNom() { 
        return nom; 
        }
    public String getPrenom() { 
        return prenom; 
        }
    public void setNom(String nom) { 
        this.nom = nom; 
        }
    public void setPrenom(String prenom) { 
        this.prenom = prenom; 
        }

    // Methode abstraite : chaque sous-classe donne son role
    public abstract String getRole();

    @Override
    public String toString() {
        return (getRole() + " : " + prenom + " " + nom);
    }
}
