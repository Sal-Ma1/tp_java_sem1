import java.util.Scanner;

public class permutation {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("entrez la premiere valeur a:");
    int a =sc.nextInt();
     System.out.println("entrez la premiere valeur b:");
    int b =sc.nextInt();
    System.out.println("avont permutation :a"+a+",b="+b);
    a=a+b;
    b=a-b;
    a=a-b;
 System.out.println("apres permutation :a"+a+",b="+b);
  
    }

}

