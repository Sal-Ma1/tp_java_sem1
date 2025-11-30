public class app4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        // 1. Validation (n > 5)
        do {
            System.out.print("Donner la taille du tableau (n > 5): ");
            n = sc.nextInt();
        } while (n <= 5);

        double[] tableau = new double[n];

        System.out.println("Remplir le tableau de réels :");
        for (int i = 0; i < n; i++) {
            System.out.print("T[" + i + "] = ");
            tableau[i] = sc.nextDouble();
        }

        // 2. Décalage à gauche (circulaire)
        // On garde le premier élément pour le mettre à la fin
        double premier = tableau[0];

        for (int i = 0; i < n - 1; i++) {
            tableau[i] = tableau[i + 1];
        }
        
        tableau[n - 1] = premier; // Le premier devient le dernier

        // 3. Affichage après décalage
        System.out.println("Tableau après décalage à gauche :");
        for (int i = 0; i < n; i++) {
            System.out.print(tableau[i] + " | ");
        }
    }
}

