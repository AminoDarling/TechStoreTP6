// Categorie 1 : Ordinateur (a en plus la RAM)
public class Ordinateur extends Article {
    private int ram;

    public Ordinateur(String reference, String nom, double prix, int ram) {
        super(reference, nom, prix);
        this.ram = ram;
    }

    public int getRam() {
        return ram; 
        }
    public void setRam(int ram) { 
        this.ram = ram; 
        }

    @Override
    public String toString() {
        return (super.toString() + " | RAM : " + ram + " Go");
    }
}
