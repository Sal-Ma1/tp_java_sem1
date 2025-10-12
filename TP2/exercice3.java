import java.util.Scanner;

public class exercice3 {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("entre un nombre entre 1 et 10");
int n = sc.nextInt();
if(n<1||n>1){
    System.out.println("erreur");
}else{
    System.out.println("table de multiplication de"+n+"est:");
    for (int i = 1; i <= 10; i++) {
         System.out.println(n+"x"+i+"="+(n*i));
    }
}
}
}