public class application1 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nl, nc;

        // 1
        do {
            System.out.print("Donner le nombre de lignes (nl<50) : ");
            nl = sc.nextInt();
        } while (nl <= 0 || nl >= 50);

        // 2
        do {
            System.out.print("Donner le nombre de colonnes (nc<50) : ");
            nc = sc.nextInt();
        } while (nc <= 0 || nc >= 50);

        int[][] M = new int[nl][nc];

        // 3
        System.out.println("Remplir la matrice : ");
        for (int i = 0; i < nl; i++) {
            for (int j = 0; j < nc; j++) {
                System.out.print("M[" + i + "][" + j + "] = ");
                M[i][j] = sc.nextInt();
            }
        }

        //4
        System.out.print("Donner un entier X à rechercher : ");
        int X = sc.nextInt();

        // 5
        boolean existe = false;
        for (int i = 0; i < nl; i++) {
            for (int j = 0; j < nc; j++) {
                if (M[i][j] == X) {
                    existe = true;
                }
            }
        }

        //6
        if (existe)
            System.out.println("X existe dans la matrice.");
        else
            System.out.println("X n'existe pas dans la matrice.");
    }
}
