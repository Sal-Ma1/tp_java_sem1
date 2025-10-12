import java.util.Scanner;

public class exercice2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le numéro du mois (1 à 12) : ");
        int mois = sc.nextInt();

        String saison;

        if (mois == 12 || mois == 1 || mois == 2)
            saison = "Hiver";
        else if (mois == 3 || mois == 4 || mois == 5)
            saison = "Printemps";
        else if (mois == 6 || mois == 7 || mois == 8)
            saison = "Été";
        else if (mois == 9 || mois == 10 || mois == 11)
            saison = "Automne";
        else
            saison = "Invalide";

        if (saison.equals("Invalide"))
            System.out.println("Le mois n'existe pas !");
        else
            System.out.println("Le mois n° " + mois + " correspond à la saison : " + saison);
    }
}