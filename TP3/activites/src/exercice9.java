public class exercice9 {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Saisir vos coordonnées séparées par des virgules :");
        System.out.println("(Nom, Prénom, CIN, Date de naissance, Ville d'origine, Spécialité du bac, Année du bac)");
        String ligne = sc.nextLine();

        String[] data = ligne.split(",");

        if (data.length != 7) {
            System.out.println("Erreur : vous devez entrer exactement 7 informations séparées par des virgules.");
            return;
        }

        String nom = data[0].trim();
        String prenom = data[1].trim();
        String cin = data[2].trim();
        String naissance = data[3].trim();
        String ville = data[4].trim();
        String bac = data[5].trim();
        int annee = Integer.valueOf(data[6].trim());

        System.out.println("Votre nom est : " + nom);
        System.out.println("Votre prénom est : " + prenom);
        System.out.println("Votre CIN est : " + cin);
        System.out.println("Votre date de naissance est : " + naissance);
        System.out.println("Votre ville d'origine est : " + ville);
        System.out.println("Votre spécialité de bac est : " + bac);
        System.out.println("Vous avez obtenu votre bac en : " + annee);

        sc.close();
    }
}

