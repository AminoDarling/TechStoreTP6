import java.util.Scanner;

// Programme principal
public class Main {
    static Scanner sc = new Scanner(System.in);

    //lire proprement au clavier : entier<-, double, texte
    static int lireEntier(String message) {
        System.out.print(message);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } 
        catch (NumberFormatException e) {
            return -1;
        }
    }
    //lire proprement au clavier : entier, double<-, texte
    static double lireDouble(String message) {
        System.out.print(message);
        try {
            return Double.parseDouble(sc.nextLine().trim());
        } 
        catch (NumberFormatException e) {
            return -1;
        }
    }
    //lire proprement au clavier : entier, double, texte<-
    static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    public static void main(String[] args) {
        // Objets de depart : stock, gerant, client
        Stock stock = new Stock();
        Administrateur gerant = new Administrateur("Ben Ali", "Sami", stock);
        Client client = new Client("Trabelsi", "Amel");

        gerant.ajouterArticle("PC01", "Laptop HP", 1800.0, 16, 5);
        gerant.ajouterArticle("PC02", "Laptop Lenovo", 1500.0, 8, 3);
        gerant.ajouterArticle("TEL01", "Smartphone Samsung", 900.0, "Noir", 10);
        gerant.ajouterArticle("TEL02", "Smartphone Xiaomi", 600.5, "Bleu", 8);

        int choix;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("0 : Gerant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");
            choix = lireEntier("Votre choix : ");

            if (choix == 0) {
                menuGerant(gerant);
            } 
            else if (choix == 1) {
                menuClient(client, stock);
            } 
            else if (choix != 2) {
                System.out.println("Choix invalide.");
            }
        } while (choix != 2);

        System.out.println("Au revoir !");
    }

    // ---------- Menu du gerant ----------
    static void menuGerant(Administrateur gerant) {
        int choix;
        do {
            System.out.println("\n--- Menu Gerant ---");
            System.out.println("0 : Ajouter un ordinateur");
            System.out.println("1 : Ajouter un telephone");
            System.out.println("2 : Modifier un article");
            System.out.println("3 : Supprimer un article");
            System.out.println("4 : Afficher le stock");
            System.out.println("5 : Afficher mes informations");
            System.out.println("6 : Quitter");
            choix = lireEntier("Votre choix : ");

            if (choix == 0) {
                String ref = lireTexte("Reference : ");
                String nom = lireTexte("Nom : ");
                double prix = lireDouble("Prix : ");
                int ram = lireEntier("RAM (Go) : ");
                int qte = lireEntier("Quantite : ");
                gerant.ajouterArticle(ref, nom, prix, ram, qte);
                System.out.println("Ordinateur ajoute.");
            } 
            else if (choix == 1) {
                String ref = lireTexte("Reference : ");
                String nom = lireTexte("Nom : ");
                double prix = lireDouble("Prix : ");
                String couleur = lireTexte("Couleur : ");
                int qte = lireEntier("Quantite : ");
                gerant.ajouterArticle(ref, nom, prix, couleur, qte);
                System.out.println("Telephone ajoute.");
            } 
            else if (choix == 2) {
                String ref = lireTexte("Reference de l'article : ");
                String nom = lireTexte("Nouveau nom : ");
                double prix = lireDouble("Nouveau prix : ");
                int qte = lireEntier("Nouvelle quantite : ");
                if (gerant.modifierArticle(ref, nom, prix, qte)) {
                    System.out.println("Article modifie.");
                } 
                else {
                    System.out.println("Reference introuvable.");
                }
            } 
            else if (choix == 3) {
                String ref = lireTexte("Reference de l'article : ");
                if (gerant.supprimerArticle(ref)) {
                    System.out.println("Article supprime.");
                } 
                else {
                    System.out.println("Reference introuvable.");
                }
            } 
            else if (choix == 4) {
                gerant.afficherStock();
            } 
            else if (choix == 5) {
                System.out.println(gerant);
            } 
            else if (choix != 6) {
                System.out.println("Choix invalide.");
            }
        } while (choix != 6);
    }

    // ---------- Menu du client ----------
    static void menuClient(Client client, Stock stock) {
        System.out.println("\nBonjour cher/chere client(e)");
        int choix;
        do {
            System.out.println("\n--- Menu Client ---");
            System.out.println("0 : Ajouter un article au panier");
            System.out.println("1 : Consulter mon panier");
            System.out.println("2 : Consulter les articles en stock");
            System.out.println("3 : Mettre a jour la quantite d'un article dans le panier");
            System.out.println("4 : Supprimer un article du panier");
            System.out.println("5 : Finaliser la commande");
            System.out.println("6 : Annuler la commande");
            System.out.println("7 : Quitter");
            choix = lireEntier("Votre choix : ");

            if (choix == 0) {
                String ref = lireTexte("Reference de l'article : ");
                int qte = lireEntier("Quantite : ");
                client.ajouterAuPanier(stock, ref, qte);
            }
            else if (choix == 1) {
                client.afficherMonPanier();
            } 
            else if (choix == 2) {
                System.out.println("1 : prix croissant");
                System.out.println("2 : prix decroissant");
                int ordre = lireEntier("Votre choix : ");
                if (ordre == 1) {
                    client.afficherStockCroissant(stock);
                } 
                else if (ordre == 2) {
                    client.afficherStockDecroissant(stock);
                } 
                else {
                    System.out.println("Choix invalide.");
                }
            } 
            else if (choix == 3) {
                String ref = lireTexte("Reference de l'article : ");
                int qte = lireEntier("Nouvelle quantite : ");
                client.mettreAjourQuantite(ref, qte);
            } 
            else if (choix == 4) {
                String ref = lireTexte("Reference de l'article : ");
                client.supprimerArticle(ref);
            } 
            else if (choix == 5) {
                client.finaliserCommande(stock);
            } 
            else if (choix == 6) {
                client.annulerCommande();
            } 
            else if (choix != 7) {
                System.out.println("Choix invalide.");
            }
        } while (choix != 7);
    }
}
