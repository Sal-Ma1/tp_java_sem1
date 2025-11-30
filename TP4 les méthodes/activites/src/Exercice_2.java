public class Exercice_2 {
public static int lectureN() {
Scanner sc = new Scanner(System.in);
int n;
do {
System.out.print("Entrez un entier positif : ");
n = sc.nextInt();
} while (n <= 0);
return n;
}
public static void main(String[] args) {
int n = lectureN();
int nb = compter(n);
System.out.println("Le nombre de chiffres de " + n + " est : " +
nb);
}
public static int compter(int x) {
int c = 0;
while (x > 0) {
c++;
x = x / 10;
}
return c;
}
}
