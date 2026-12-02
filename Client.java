package TechStore;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Client extends Personne {
    private ArrayList<Element> panier;
    private static int idFacture = 0;

    public Client(ArrayList<Element> panier, String cin, String nom, String prenom, Adresse address) {
        super(cin, nom, prenom, address);
        this.panier = panier;
    }

    public Client(String cin, String nom, String prenom, Adresse address) {
        super(cin, nom, prenom, address);
        this.panier = new ArrayList<Element>();
    }

    public ArrayList<Element> getPanier() {
        return panier;
    }

    public void setPanier(ArrayList<Element> panier) {
        this.panier = panier;
    }

    public Element trouverArticle(String ref) {
        for (Element e : panier) {
            if (e.getReferenceArticle().equals(ref)) {
                return e;
            }
        }
        return null;
    }


    public boolean ajouterAuPanier(Stock s, String ref, long quantite) {
        if (quantite <= 0) {
            return false;
        }
        Element enStock = s.trouverArticle(ref);
        if (enStock == null) {
            return false;
        }
        Element dansPanier = trouverArticle(ref);
        long dejaDansPanier = 0;
        if (dansPanier != null) {
            dejaDansPanier = dansPanier.getQuantite();
        }
        if (dejaDansPanier + quantite > enStock.getQuantite()) {
            return false;
        }
        if (dansPanier == null) {
            panier.add(new Element(enStock.getArticle(), quantite));
        } else {
            dansPanier.incrementQunatite(quantite);
        }
        return true;
    }

    public boolean mettreAjourQuantite(String ref, long quantite) {
        Element e = trouverArticle(ref);
        if (e == null || quantite <= 0) {
            return false;
        }
        e.setQuantite(quantite);
        return true;
    }

    public boolean supprimerArticle(String ref) {
        Element e = trouverArticle(ref);
        if (e == null) {
            return false;
        }
        panier.remove(e);
        return true;
    }

    public void annulerCommande() {
        panier.clear();
    }

    public double calculerTotal() {
        double total = 0;
        for (Element e : panier) {
            total += e.getPrixArticle() * e.getQuantite();
        }
        return total;
    }

    @Override
    public String toString() {
        String res = "Client [" + super.toString() + "]\nPanier:";
        if (panier.isEmpty()) {
            return res + " vide";
        }
        for (Element e : panier) {
            res += "\n  " + e;
        }
        return res;
    }

    public void afficherMonPanier() {
        System.out.println(this.toString());
        if (!panier.isEmpty()) {
            System.out.println("Total du panier: " + calculerTotal());
        }
    }

    public void afficherStockCroissant(Stock s) {
        s.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock s) {
        s.afficherDecroissant();
    }

    public double genererFacture() {
        double total = 0;
        String facture = "Client: " + getNom() + " " + getPrenom() + " (CIN " + getCin() + ")\n\n";
        facture += "Article \t Quantite \t Prix unitaire \n";
        String file = "Facture_" + idFacture + "_" + System.currentTimeMillis() + ".txt";
        for (Element e : getPanier()) {
            total += e.getPrixArticle() * e.getQuantite();
            facture += e.getReferenceArticle()
                + " \t \t \t " + e.getQuantite()
                + "\t\t\t" + e.getPrixArticle() + " \n";
        }
        facture += "\n------------------------------\n"
            + "\t\t Total:\t" + total;

        BufferedWriter br;
        try {
            br = new BufferedWriter(new FileWriter(file));
            br.write(facture + "\n\n");
            br.close();
            System.out.println("Facture enregistree: " + file);
        } catch (IOException e) {
            e.printStackTrace();
        }

        idFacture++;
        return total;
    }


    public boolean finaliserCommande(Stock s) {
        if (panier.isEmpty()) {
            System.out.println("Votre panier est vide.");
            return false;
        }

        for (Element e : panier) {
            Element enStock = s.trouverArticle(e.getReferenceArticle());
            if (enStock == null || enStock.getQuantite() < e.getQuantite()) {
                System.out.println("Stock insuffisant ou article indisponible: " + e.getReferenceArticle());
                return false;
            }
        }
        double total = genererFacture();
        System.out.println("Total: " + total);
        for (Element e : panier) {
            s.decrementerQuantiteArticle(e.getReferenceArticle(), e.getQuantite());
        }
        panier.clear();
        return true;
    }
}
