public class app2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        // 1. Lire la taille n (n > 0)
        do {
            System.out.print("Donner la taille du tableau (n > 0): ");
            n = sc.nextInt();
        } while (n <= 0);

        int[] tableau = new int[n];
        int sommeImpairs = 0;

        // 2. Remplir le tableau et calculer la somme des impairs
        System.out.println("Remplir le tableau :");
        for (int i = 0; i < n; i++) {
            System.out.print("T[" + i + "] = ");
            tableau[i] = sc.nextInt();

            // Vérifier si le nombre est impair (le reste de la division par 2 n'est pas 0)
            if (tableau[i] % 2 != 0) {
                sommeImpairs += tableau[i];
            }
        }

        // 3. Afficher le résultat
        System.out.println("La somme des entiers impairs est : " + sommeImpairs);
    }
}

