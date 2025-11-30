public class Exercice_3 {
public static void main(String[] args) {
int n = lectureN();
int somme = calculeSomme(n);
System.out.println("La somme des " + n + " premiers carrés est : " +
somme);
}
public static int lectureN() {
Scanner sc = new Scanner(System.in);
int n;
do {
System.out.print("Donner un entier strictement positif : ");
n = sc.nextInt();
} while (n <= 0);
return n;
}
public static int calculeSomme(int n) {
int somme = 0;
for (int i = 1; i <= n; i++) {
somme += i * i;
}
return somme;
}
}
