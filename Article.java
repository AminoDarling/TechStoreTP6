// Un article du magasin (reference, nom, prix)
public class Article {
    private String reference;
    private String nom;
    private double prix;

    public Article(String reference, String nom, double prix) {
        this.reference = reference;
        this.nom = nom;
        this.prix = prix;
    }

    public String getReference() { 
        return reference; 
        }

    public String getNom() { 
        return nom; 
        }
        
    public double getPrix() { 
        return prix; 
        }

    public void setNom(String nom) { 
        this.nom = nom; 
        }
        
    public void setPrix(double prix) { 
        this.prix = prix; 
        }


    @Override
    public String toString() {
        return (reference + " | " + nom + " | " + prix + " DT");
    }
}
