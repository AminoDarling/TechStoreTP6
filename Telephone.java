// Categorie 2 : Telephone (a en plus la couleur)
public class Telephone extends Article {
    private String couleur;

    public Telephone(String reference, String nom, double prix, String couleur) {
        super(reference, nom, prix);
        this.couleur = couleur;
    }

    public String getCouleur() { 
        return couleur; 
        }

    public void setCouleur(String couleur) { 
        this.couleur = couleur; 
        }

    @Override
    public String toString() {
        return (super.toString() + " | Couleur : " + couleur);
    }
}
