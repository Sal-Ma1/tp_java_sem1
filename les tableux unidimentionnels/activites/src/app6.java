public class app6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, p, x;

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

        // Lire X et P
        System.out.print("Entrer l'entier X à insérer : ");
        x = sc.nextInt();
        
        do {
            System.out.print("Entrer la position p (1 <= p <= " + n + ") : ");
            p = sc.nextInt();
        } while (p < 1 || p > n);

        // Créer un nouveau tableau plus grand
        int[] nouveauT = new int[n + 1];
        
        // p est donné en 1..n, mais l'index java est 0..n-1. 
        // L'index d'insertion est p-1.
        int indexInsertion = p - 1;

        for (int i = 0; i < n + 1; i++) {
            if (i < indexInsertion) {
                nouveauT[i] = T[i];
            } else if (i == indexInsertion) {
                nouveauT[i] = x;
            } else {
                nouveauT[i] = T[i - 1];
            }
        }

        // Affichage
        System.out.println("Tableau après insertion :");
        for (int val : nouveauT) System.out.print(val + " ");
    }
}

