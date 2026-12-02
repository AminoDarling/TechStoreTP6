import java.util.Comparator;

// Comparateur : trie les elements par prix (code fourni dans le TP)
public class SortbyPrice implements Comparator<Element> {
    public int compare(Element a, Element b) {
        return ((int) Math.ceil(a.getPrixArticle() - b.getPrixArticle()));
    }
}
