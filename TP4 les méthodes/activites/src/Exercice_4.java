public class Exercice_4 {
public static void main(String[] args) {
System.out.println("Les nombres d’Armstrong inférieurs à 1000 sont
:");
for (int i = 1; i < 1000; i++) {
if (estArmstrong(i)) {
System.out.println(i);
}
}
public static boolean estArmstrong(int n) {
int original = n;
int somme = 0;
while (n > 0) {
int reste = n % 10;
somme += Math.pow(reste, 3);
n /= 10;
}
return somme == original;
}
}
}