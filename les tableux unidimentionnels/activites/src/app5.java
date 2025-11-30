public class app5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.print("Donner la taille (n > 0): ");
            n = sc.nextInt();
        } while (n <= 0);

        int[] T = new int[n];
        int compteurPairs = 0;

        // Remplissage avec validation (éléments positifs)
        System.out.println("Remplir le tableau (entiers positifs) :");
        for (int i = 0; i < n; i++) {
            do {
                System.out.print("T[" + i + "] = ");
                T[i] = sc.nextInt();
            } while (T[i] < 0); // Force l'utilisateur à entrer un positif

            if (T[i] % 2 == 0) {
                compteurPairs++;
            }
        }

        // Création des tableaux T1 et T2
        // Taille de T1 = nombre de pairs
        // Taille de T2 = nombre total - nombre de pairs (impairs)
        int[] T1 = new int[compteurPairs];
        int[] T2 = new int[n - compteurPairs];

        int index1 = 0;
        int index2 = 0;

        // Distribution des valeurs
        for (int i = 0; i < n; i++) {
            if (T[i] % 2 == 0) {
                T1[index1] = T[i];
                index1++;
            } else {
                T2[index2] = T[i];
                index2++;
            }
        }

        // Affichage
        System.out.print("T1 (Pairs) : ");
        for (int x : T1) System.out.print(x + " ");
        
        System.out.println();
        
        System.out.print("T2 (Impairs) : ");
        for (int x : T2) System.out.print(x + " ");
    }
}

