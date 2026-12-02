// Un element <article, quantite> (utilise dans le stock et dans le panier)
public class Element {
    private Article article;
    private int quantite;

    public Element(Article article, int quantite) {
        this.article = article;
        this.quantite = quantite;
    }

    public Article getArticle() { return article; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    // Raccourcis utilises par les bouts de code du TP
    public String getReferenceArticle() { return article.getReference(); }
    public double getPrixArticle() { return article.getPrix(); }

    @Override
    public String toString() {
        return article + " | Quantite : " + quantite;
    }
}
