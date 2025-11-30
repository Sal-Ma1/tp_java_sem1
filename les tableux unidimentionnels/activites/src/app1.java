public class app1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;      
        do {
            System.out.print("Veuillez entrer la taille du tableau (n > 0) : ");
            while (!scanner.hasNextInt()) {
                System.out.println("Erreur : Veuillez entrer un nombre entier.");
                scanner.next();
                System.out.print("Veuillez entrer la taille du tableau (n > 0) : ");
            }
            n = scanner.nextInt();

            if (n <= 0) {
                System.out.println("Erreur : La taille doit être supérieure à 0.");
            }
        } while (n <= 0);

        int[] tableau = new int[n];

        System.out.println("Remplissage du tableau avec des entiers à 2 chiffres (10 à 99) ");

        for (int i = 0; i < n; i++) {
            int saisie;
            boolean valide;

            do {
                System.out.print("Entrez la valeur pour la case T[" + i + "] : ");
                while (!scanner.hasNextInt()) {
                     System.out.println("Erreur : Ce n'est pas un entier.");
                     scanner.next();
                     System.out.print("Entrez la valeur pour la case T[" + i + "] : ");
                }
                saisie = scanner.nextInt();

                if (saisie >= 10 && saisie <= 99) {
                    valide = true;
                } else {
                    System.out.println("Erreur : Le nombre doit être composé de deux chiffres (entre 10 et 99). Réessayez.");
                    valide = false;
                }

            } while (!valide); 

            tableau[i] = saisie;
        }

        System.out.println("\n--- Contenu final du tableau ---");
        System.out.print("[ ");
        for (int i = 0; i < n; i++) {
            System.out.print(tableau[i]);
            if (i < n - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println(" ]");

        scanner.close();
    }
}
}
