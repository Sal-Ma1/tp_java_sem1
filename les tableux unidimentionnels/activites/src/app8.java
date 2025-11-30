public class app8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        // 1. Validation taille (n > 10)
        do {
            System.out.print("Nombre d'élèves (n > 10): ");
            n = sc.nextInt();
        } while (n <= 10);

        double[] notes = new double[n];
        double somme = 0;

        // 2. Saisie des notes avec validation (0 <= note <= 20)
        System.out.println("Saisir les notes (0 à 20) :");
        for (int i = 0; i < n; i++) {
            do {
                System.out.print("Note élève " + (i + 1) + " : ");
                notes[i] = sc.nextDouble();
            } while (notes[i] < 0 || notes[i] > 20);
            
            somme += notes[i];
        }

        // 3. Calcul de la moyenne
        double moyenne = somme / n;
        System.out.printf("Moyenne de la classe : %.2f%n", moyenne);

        // 4. Compter les notes > moyenne
        int countSup = 0;
        for (int i = 0; i < n; i++) {
            if (notes[i] > moyenne) {
                countSup++;
            }
        }

        System.out.println("Nombre de notes supérieures à la moyenne : " + countSup);
    }
}

