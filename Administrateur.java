// Le gerant du magasin
public class Administrateur extends Personne {
    private Stock stock;

    // Constructeur 1 : stock vide
    public Administrateur(String nom, String prenom) {
        super(nom, prenom);
        this.stock = new Stock();
    }

    // Constructeur 2 : stock passe en parametre
    public Administrateur(String nom, String prenom, Stock stock) {
        super(nom, prenom);
        this.stock = stock;
    }

    public Stock getStock() { 
        return stock;
        }
        
    public void setStock(Stock stock) { 
        this.stock = stock; 
        }

    @Override
    public String getRole() { 
        return "Administrateur"; 
        }

    // Ajouter un Ordinateur (parametre en plus : ram)
    public void ajouterArticle(String ref, String nom, double prix, int ram, int quantite) {
        stock.ajouter(new Ordinateur(ref, nom, prix, ram), quantite);
    }

    // Ajouter un Telephone (parametre en plus : couleur)
    public void ajouterArticle(String ref, String nom, double prix, String couleur, int quantite) {
        stock.ajouter(new Telephone(ref, nom, prix, couleur), quantite);
    }

    // Modifier le nom, le prix et la quantite d'un article
    public boolean modifierArticle(String ref, String nouveauNom, double nouveauPrix, int nouvelleQuantite) {
        Element e = stock.trouverElement(ref);
        if (e == null) {
            return false;
        }
        
        e.getArticle().setNom(nouveauNom);
        e.getArticle().setPrix(nouveauPrix);
        e.setQuantite(nouvelleQuantite);
        return true;
    }

    public boolean supprimerArticle(String ref) {
        return stock.supprimer(ref);
    }

    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return (super.toString() + "\nStock :\n" + stock);
    }
}
