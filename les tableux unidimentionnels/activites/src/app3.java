public class app3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        // 1. Validation de la taille
        do {
            System.out.print("Donner la taille du tableau (n > 0): ");
            n = sc.nextInt();
        } while (n <= 0);

        int[] tableau = new int[n];

        // 2. Remplissage
        System.out.println("Remplir le tableau :");
        for (int i = 0; i < n; i++) {
            System.out.print("T[" + i + "] = ");
            tableau[i] = sc.nextInt();
        }

        // 3. Lire X
        System.out.print("Entrer l'entier X à chercher : ");
        int x = sc.nextInt();

        // 4. Recherche et comptage
        int occurrences = 0;
        boolean existe = false;

        for (int i = 0; i < n; i++) {
            if (tableau[i] == x) {
                existe = true;
                occurrences++;
            }
        }

        // 5. Affichage
        if (existe) {
            System.out.println(x + " existe dans le tableau.");
            System.out.println("Nombre d'occurrences : " + occurrences);
        } else {
            System.out.println(x + " n'existe pas dans le tableau.");
        }
    }
}

