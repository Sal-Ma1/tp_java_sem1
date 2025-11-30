public class Factorielle {
public static int FACT(int n) {
int f = 1;
for (int i = 1; i <= n; i++) {
f = f * i;
}
return f;
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Donner un entier positif : ");
int n = sc.nextInt();
int resultat = FACT(n);
System.out.println("La factorielle de " + n + " est : " + resultat);
}
}
