package gestionMagasin;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Magasin magasin = new Magasin();
        magasin.ajouterProduit(new Produit(1, "Clavier", 29.99, 10));
        magasin.ajouterProduit(new Produit(2, "Souris", 15.5, 5));
        magasin.ajouterProduit(new Produit(3, "Ecran", 149.0, 3));
        magasin.ajouterProduit(new Produit(4, "Casque", 59.9, 0));

        Client client = new Client(1, "Mahmoud ABOUKAMAR", "mahmoudaboukamar@outlook.fr");
        Panier panier = new Panier();

        System.out.println("Bienvenue " + client.getNom() + " !");

        int choix = 0;
        while (choix != 5) {
            System.out.println();
            System.out.println("--- Menu Magasin ---");
            System.out.println("1. Afficher les produits disponibles");
            System.out.println("2. Ajouter un produit au panier");
            System.out.println("3. Afficher le panier");
            System.out.println("4. Passer la commande");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            if (choix == 1) {
                magasin.afficherProduitsDisponibles();
            } else if (choix == 2) {
                System.out.print("Nom du produit : ");
                String nom = sc.nextLine();
                Produit p = magasin.trouverProduitParNom(nom);
                if (p == null) {
                    System.out.println("Produit introuvable.");
                } else if (p.getQuantite() == 0) {
                    System.out.println("Désolé, " + p.getNom() + " est en rupture de stock.");
                } else {
                    panier.ajouterProduit(p);
                    p.setQuantite(p.getQuantite() - 1);
                }
            } else if (choix == 3) {
                panier.afficherPanier();
            } else if (choix == 4) {
                if (panier.getProduits().isEmpty()) {
                    System.out.println("Impossible, le panier est vide.");
                } else {
                    Commande commande = new Commande(client, panier);
                    System.out.println("Commande validée !");
                    commande.afficherDetailsCommande();
                    panier.vider();
                }
            } else if (choix == 5) {
                System.out.println("Au revoir !");
            } else {
                System.out.println("Choix invalide.");
            }
        }
        sc.close();
    }
}
