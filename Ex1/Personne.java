package Ex1;

import java.time.Year;

public class Personne {

    // attributs en private pour respecter l'encapsulation
    private String nom;
    private String prenom;
    private int anNaissance;

    // compteur commun a toutes les personnes (static)
    private static int nbPersonnes = 0;

    // constructeur naturel
    public Personne(String nom, String prenom, int anNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.anNaissance = anNaissance;
        nbPersonnes++;
        afficherNbPers();
    }

    // constructeur avec nom = "Inconnu"
    public Personne(String prenom, int anNaissance) {
        this("Inconnu", prenom, anNaissance);
    }

    // constructeur par defaut, il appelle le premier constructeur
    public Personne() {
        this("Potter", "Harry", 1980);
    }

    // getters
    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAnNaissance() {
        return anNaissance;
    }

    // setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAnNaissance(int anNaissance) {
        this.anNaissance = anNaissance;
    }

    // Exercice 2
    public int calculerAge() {
        int anneeActuelle = Year.now().getValue();
        return anneeActuelle - anNaissance;
    }

    public void afficherInfos() {
        System.out.println("Nom: " + nom);
        System.out.println("Prénom: " + prenom);
        System.out.println("Âge: " + calculerAge());
    }

    public void mange(String aliment) {
        System.out.println(nom + " " + prenom + " mange un/une " + aliment);
    }

    public static void afficherNbPers() {
        System.out.println("Nombre de personnes créées : " + nbPersonnes);
    }

    // Exercice 3
    public static boolean isBissextile(int annee) {
        if ((annee % 4 == 0 && annee % 100 != 0) || annee % 400 == 0) {
            return true;
        }
        return false;
    }

    public static boolean estPremier(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void afficherPremiers(int annee) {
        System.out.println("Nombres premiers <= " + annee + " :");
        int compteur = 0;
        for (int i = 2; i <= annee; i++) {
            if (estPremier(i)) {
                System.out.print(i + " ");
                compteur++;
                if (compteur % 15 == 0) {
                    System.out.println();
                }
            }
        }
        System.out.println();
        System.out.println("Il y en a " + compteur);
    }

    public static boolean isPalindrome(String mot) {
        // on enleve les espaces et on met tout en minuscule
        String s = mot.replace(" ", "").toLowerCase();
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("=== Création des personnes ===");
        Personne personne1 = new Personne("Dupont", "Jean", 2004);
        Personne personne2 = new Personne("Anna", 2002);
        Personne personne3 = new Personne();

        System.out.println();
        System.out.println("=== Getters ===");
        System.out.println(personne1.getNom() + " " + personne1.getPrenom() + " né en " + personne1.getAnNaissance());
        System.out.println(personne2.getNom() + " " + personne2.getPrenom() + " né en " + personne2.getAnNaissance());
        System.out.println(personne3.getNom() + " " + personne3.getPrenom() + " né en " + personne3.getAnNaissance());

        System.out.println();
        System.out.println("=== Setters ===");
        personne1.setPrenom("Jacques");
        personne1.setAnNaissance(1991);
        System.out.println("personne1 après modification : " + personne1.getNom() + " " + personne1.getPrenom() + " " + personne1.getAnNaissance());

        System.out.println();
        System.out.println("=== afficherInfos() et calculerAge() ===");
        personne1.afficherInfos();
        System.out.println();
        personne2.afficherInfos();
        System.out.println();
        personne3.afficherInfos();
        System.out.println("Âge de Harry avec calculerAge() : " + personne3.calculerAge());

        System.out.println();
        System.out.println("=== mange() ===");
        personne1.mange("Sandwich");
        personne2.mange("Pomme");
        personne3.mange("Chocogrenouille");

        System.out.println();
        System.out.println("=== afficherNbPers() ===");
        afficherNbPers();
        Personne personne4 = new Personne("Martin", "Lucie", 2000);

        System.out.println();
        System.out.println("=== Exercice 3 : bissextile ===");
        System.out.println(personne1.getAnNaissance() + " bissextile ? " + isBissextile(personne1.getAnNaissance()));
        System.out.println(personne2.getAnNaissance() + " bissextile ? " + isBissextile(personne2.getAnNaissance()));
        System.out.println(personne3.getAnNaissance() + " bissextile ? " + isBissextile(personne3.getAnNaissance()));
        System.out.println("1900 bissextile ? " + isBissextile(1900));
        System.out.println("2000 bissextile ? " + isBissextile(2000));

        System.out.println();
        System.out.println("=== Exercice 3 : nombres premiers ===");
        afficherPremiers(personne3.getAnNaissance());

        System.out.println();
        System.out.println("=== Exercice 3 : palindromes ===");
        System.out.println("Nom \"" + personne2.getNom() + "\" palindrome ? " + isPalindrome(personne2.getNom()));
        System.out.println("Prénom \"" + personne2.getPrenom() + "\" palindrome ? " + isPalindrome(personne2.getPrenom()));
        System.out.println("Année " + personne2.getAnNaissance() + " palindrome ? " + isPalindrome(String.valueOf(personne2.getAnNaissance())));
        System.out.println("Prénom \"" + personne4.getPrenom() + "\" palindrome ? " + isPalindrome(personne4.getPrenom()));
        System.out.println("\"Esope reste ici et se repose\" palindrome ? " + isPalindrome("Esope reste ici et se repose"));
    }
}
