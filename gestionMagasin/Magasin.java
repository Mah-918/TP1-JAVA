package gestionMagasin;

import java.util.ArrayList;

public class Magasin {

    private ArrayList<Produit> produits;

    public Magasin() {
        produits = new ArrayList<Produit>();
    }

    public void ajouterProduit(Produit produit) {
        produits.add(produit);
    }

    public void afficherProduitsDisponibles() {
        System.out.println("Produits disponibles :");
        for (Produit p : produits) {
            if (p.getQuantite() > 0) {
                p.afficherDetails();
            }
        }
    }

    public Produit trouverProduitParNom(String nom) {
        for (Produit p : produits) {
            if (p.getNom().equalsIgnoreCase(nom)) {
                return p;
            }
        }
        return null;
    }
}
