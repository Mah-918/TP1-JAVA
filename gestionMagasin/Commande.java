package gestionMagasin;

import java.util.ArrayList;

public class Commande {

    private static int compteur = 0;

    private int idCommande;
    private Client client;
    private ArrayList<Produit> produitsCommandes;
    private double total;

    public Commande(Client client, Panier panier) {
        compteur++;
        this.idCommande = compteur;
        this.client = client;
        // on copie la liste pour que la commande reste la meme si on vide le panier
        this.produitsCommandes = new ArrayList<Produit>(panier.getProduits());
        this.total = panier.calculerTotal();
    }

    public int getIdCommande() {
        return idCommande;
    }

    public double getTotal() {
        return total;
    }

    public void afficherDetailsCommande() {
        System.out.println("Commande n°" + idCommande);
        client.afficherDetails();
        System.out.println("Produits commandés :");
        for (Produit p : produitsCommandes) {
            System.out.println("- " + p.getNom() + " : " + p.getPrix() + " €");
        }
        System.out.println("Total de la commande : " + total + " €");
    }
}
