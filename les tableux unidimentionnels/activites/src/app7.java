public class app7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, p;

        do {
            System.out.print("Taille du tableau (n > 0): ");
            n = sc.nextInt();
        } while (n <= 0);

        int[] T = new int[n];
        System.out.println("Remplir le tableau :");
        for (int i = 0; i < n; i++) {
            System.out.print("T[" + i + "] = ");
            T[i] = sc.nextInt();
        }

        do {
            System.out.print("Position à supprimer p (1 <= p <= " + n + ") : ");
            p = sc.nextInt();
        } while (p < 1 || p > n);

        // Créer un tableau plus petit
        int[] nouveauT = new int[n - 1];
        int indexSuppression = p - 1;
        int j = 0; // Index pour le nouveau tableau

        for (int i = 0; i < n; i++) {
            if (i == indexSuppression) {
                continue; // On saute l'élément à supprimer
            }
            nouveauT[j] = T[i];
            j++;
        }

        // Affichage
        System.out.println("Tableau après suppression :");
        for (int val : nouveauT) System.out.print(val + " ");
    }
}

