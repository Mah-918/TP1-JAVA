package gestionMagasin;

import java.util.ArrayList;

public class Panier {

    private ArrayList<Produit> produits;

    public Panier() {
        produits = new ArrayList<Produit>();
    }

    public ArrayList<Produit> getProduits() {
        return produits;
    }

    public void ajouterProduit(Produit produit) {
        produits.add(produit);
        System.out.println(produit.getNom() + " ajouté au panier.");
    }

    public void supprimerProduit(Produit produit) {
        if (produits.remove(produit)) {
            System.out.println(produit.getNom() + " supprimé du panier.");
        } else {
            System.out.println("Ce produit n'est pas dans le panier.");
        }
    }

    public void afficherPanier() {
        if (produits.isEmpty()) {
            System.out.println("Le panier est vide.");
            return;
        }
        System.out.println("Contenu du panier :");
        for (Produit p : produits) {
            System.out.println("- " + p.getNom() + " : " + p.getPrix() + " €");
        }
        System.out.println("Total : " + calculerTotal() + " €");
    }

    public double calculerTotal() {
        double total = 0;
        for (Produit p : produits) {
            total = total + p.getPrix();
        }
        return total;
    }

    public void vider() {
        produits.clear();
    }
}
