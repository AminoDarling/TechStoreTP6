import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

// Un client : il a un panier d'elements <article, quantite>
public class Client extends Personne {
    private ArrayList<Element> panier ;

    // Constructeur 1 : avec un panier donne
    public Client(String nom, String prenom, ArrayList<Element> panier) {
        super(nom, prenom);
        this.panier = panier;
    }

    // Constructeur 2 : panier vide
    public Client(String nom, String prenom) {
        super(nom, prenom);
        this.panier = new ArrayList<>();
    }

    public ArrayList<Element> getPanier() { 
        return panier; 
        }

    public void setPanier(ArrayList<Element> panier) { 
        this.panier = panier; 
        }
        

    @Override
    public String getRole() { 
        return "Client"; 
        }

    // Retourne l'element du panier ayant cette reference (null sinon)
    public Element trouverArticle(String reference) {
        for (Element e : panier) {
            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    // Ajoute au panier (si deja present, on incremente la quantite)
    public void ajouterAuPanier(Stock stock, String reference, int quantite) {
        if (quantite <= 0) {
            System.out.println("La quantite doit etre positive.");
            return;
        }
        Element dansStock = stock.trouverElement(reference);
        if (dansStock == null) {
            System.out.println("Article introuvable dans le stock.");
            return;
        }
        Element dansPanier = trouverArticle(reference);
        int dejaDansPanier = (dansPanier == null) ? 0 : dansPanier.getQuantite();
        if (dejaDansPanier + quantite > dansStock.getQuantite()) {
            System.out.println("Quantite insuffisante en stock (disponible : " + dansStock.getQuantite() + ").");
            return;
        }
        if (dansPanier != null) {
            dansPanier.setQuantite(dejaDansPanier + quantite);
        } else {
            panier.add(new Element(dansStock.getArticle(), quantite));
        }
        System.out.println("Article ajoute au panier.");
    }

    // Change la quantite d'un article du panier
    public void mettreAjourQuantite(String reference, int nouvelleQuantite) {
        Element e = trouverArticle(reference);
        if (e == null) {
            System.out.println("Cet article n'est pas dans le panier.");
        } else if (nouvelleQuantite <= 0) {
            System.out.println("La quantite doit etre positive (utilisez la suppression sinon).");
        } else {
            e.setQuantite(nouvelleQuantite);
            System.out.println("Quantite mise a jour.");
        }
    }

    // Supprime un article du panier
    public void supprimerArticle(String reference) {
        Element e = trouverArticle(reference);
        if (e == null) {
            System.out.println("Cet article n'est pas dans le panier.");
        } else {
            panier.remove(e);
            System.out.println("Article supprime du panier.");
        }
    }

    public void annulerCommande() {
        panier.clear();
        System.out.println("Commande annulee : le panier est vide.");
    }

    @Override
    public String toString() {
        String s = super.toString() + "\nPanier :\n";
        if (panier.isEmpty()) {
            return s + "(panier vide)\n";
        }
        for (Element e : panier) {
            s += e.toString() + "\n";
        }
        return s;
    }

    public void afficherMonPanier() {
        System.out.println(this);
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    // Finaliser : facture + total + retirer du stock + vider le panier
    public void finaliserCommande(Stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Votre panier est vide.");
            return;
        }
        double total = genererFacture();
        System.out.println("Total de l'achat : " + total + " DT");
        for (Element e : panier) {
            stock.retirerQuantite(e.getReferenceArticle(), e.getQuantite());
        }
        panier.clear();
    }

    // ----- Code fourni dans le TP (personnalise) -----
    private static int idFacture = 0;

    double genererFacture() {
        double total = 0;
        String facture = "Article\tQuantite\tPrix unitaire\n";

        // Dossier "factures" cree a cote du programme (au lieu du chemin /home/marwa/...)
        String path = "factures/";
        new File(path).mkdirs();
        // Nom unique : numero + heure (pour ne pas ecraser une ancienne facture)
        String file = path + "Facture_" + idFacture + "_" + System.currentTimeMillis() + ".txt";

        for (Element e : getPanier()) {
            total += e.getPrixArticle() * e.getQuantite();
            facture += e.getReferenceArticle()
                    + "\t\t\t" + e.getQuantite()
                    + "\t\t\t" + e.getPrixArticle() + "\n";
        }
        facture += "\n------------------------------\n"
                + "\t\tTotal:\t" + total;

        BufferedWriter br;
        try {
            br = new BufferedWriter(new FileWriter(file));
            br.write(facture + "\n\n");
            br.close();
            System.out.println("Facture enregistree : " + file);
        } catch (IOException e) {
            e.printStackTrace();
        }
        idFacture++;
        return total;
    }
}
