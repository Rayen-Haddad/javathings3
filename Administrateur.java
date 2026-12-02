package TechStore;

public class Administrateur extends Personne {
    private Stock stockAdmin;

    // Constructeur avec un stock passe en parametre
    public Administrateur(Stock stockAdmin, String cin, String nom, String prenom, Adresse address) {
        super(cin, nom, prenom, address);
        this.stockAdmin = stockAdmin;
    }

    // Constructeur avec un stock vide
    public Administrateur(String cin, String nom, String prenom, Adresse address) {
        super(cin, nom, prenom, address);
        this.stockAdmin = new Stock();
    }

    public Stock getStockAdmin() {
        return stockAdmin;
    }

    public void setStockAdmin(Stock stockAdmin) {
        this.stockAdmin = stockAdmin;
    }

    // Ajout d'un article de n'importe quelle categorie (Mobile, Ordinateur, ...)
    public void ajouterArticle(Article article, long quantite) {
        stockAdmin.ajouterArticle(article, quantite);
    }

    // Ajout d'un article simple (nom, prix)
    public void ajouterArticle(String nom, double prix, long quantite) {
        stockAdmin.ajouterArticle(nom, prix, quantite);
    }

    public void augmenterQuantite(String ref, long quantite) {
        stockAdmin.incrmenterQuantiteArticle(ref, quantite);
    }

    public boolean diminuerQuantite(String ref, long quantite) {
        return stockAdmin.decrementerQuantiteArticle(ref, quantite);
    }

    public void modifierArticle(String ref, String nom, double prix, long quantite) {
        stockAdmin.modifierArticle(ref, nom, prix, quantite);
    }

    public void supprimerArticle(String ref) {
        stockAdmin.supprimerArticle(ref);
    }

    public void afficherStock() {
        System.out.println(stockAdmin);
    }

    @Override
    public String toString() {
        return "Administrateur [" + super.toString() + "]\nStock:\n" + stockAdmin;
    }
}
