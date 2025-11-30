public class application3 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nl, nc;

        // 1
        do {
            System.out.print("Donner le nombre de lignes (nl<=30) : ");
            nl = sc.nextInt();
        } while (nl <= 0 || nl > 30);

        // 2
        do {
            System.out.print("Donner le nombre de colonnes (nc<=30) : ");
            nc = sc.nextInt();
        } while (nc <= 0 || nc > 30);

        int[][] M = new int[nl][nc];
        int[] T = new int[nl];

        //3
        for (int i = 0; i < nl; i++) {
            for (int j = 0; j < nc; j++) {
                System.out.print("M[" + i + "][" + j + "] = ");
                M[i][j] = sc.nextInt();
            }
        }

        // 4
        for (int i = 0; i < nl; i++) {
            int somme = 0;
            for (int j = 0; j < nc; j++) {
                somme += M[i][j];
            }
            T[i] = somme;
        }

        //5
        int min = T[0], max = T[0];
        for (int i = 1; i < nl; i++) {
            if (T[i] < min) min = T[i];
            if (T[i] > max) max = T[i];
        }

        // 6
        System.out.println("Sommes des lignes : ");
        for (int i = 0; i < nl; i++) {
            System.out.println("Ligne " + i + " = " + T[i]);
        }

        System.out.println("Somme minimale = " + min);
        System.out.println("Somme maximale = " + max);
    }
}
