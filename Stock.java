import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

// Le stock du magasin : une liste d'elements <article, quantite>
public class Stock {
    private ArrayList<Element> articleList=new ArrayList<>();

    public ArrayList<Element> getArticleList() { 
        return articleList; 
        }

    public int getArticleNb() { 
        return articleList.size(); 
        }

    // Cherche un element par reference
    public Element trouverElement(String reference) {
        for (Element e : articleList) {
            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    // Ajoute un article ; s'il existe deja, on augmente la quantite
    public void ajouter(Article article, int quantite) {
        Element existant = trouverElement(article.getReference());
        if (existant != null) {
            existant.setQuantite(existant.getQuantite() + quantite);
        } 
        else {
            articleList.add(new Element(article, quantite));
        }
    }

    // Supprime un article par reference
    public boolean supprimer(String reference) {
        Element e = trouverElement(reference);
        if (e == null) {
            return false;
        }
        articleList.remove(e);
        return true;
    }

    // Retire une quantite du stock (apres une commande)
    public void retirerQuantite(String reference, int quantite) {
        Element e = trouverElement(reference);
        if (e != null) {
            e.setQuantite(e.getQuantite() - quantite);
            if (e.getQuantite() <= 0) {
                articleList.remove(e);
            }
        }
    }

    @Override
    public String toString() {
        if (articleList.isEmpty()) {
            return "(stock vide)\n";
        }
        
        String s = "";
        for (Element e : articleList) {
            s += e.toString() + "\n";
        }
        return s;
    }

    // ----- Bouts de code fournis dans le TP -----

    public String toString(Element[] articleTable) {
        String articleDescription = "";
        for (int i = 0; i < articleTable.length; i++)
            articleDescription += articleTable[i].toString() + "\n";
        return articleDescription;
    }

    public Element[] filtrerPrix() {
        Element[] articleTable = new Element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++) {
            articleTable[i] = articleList.get(i);
        }
        Arrays.sort(articleTable, new SortbyPrice());
        return articleTable;
    }

    public void afficherCroissant() {
        Element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));
    }

    public void afficherDecroissant() {
        Element[] articleTable = filtrerPrix();
        Arrays.sort(articleTable, Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(articleTable));
    }
}
