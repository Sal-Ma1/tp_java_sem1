import java.util.Scanner;

public class exercice1 {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
        System.out.println("entrez la tomperature de l'eau");
        double t= sc.nextFloat();
        if(t<=0){
            System.out.println("l'eau est sous forme de glace");}
            else if(t>0&&t<=100){
                System.out.println("l'eau est a l'etat liquide");
            }
            else{
                System.out.println("l'eau est sous forme de vapeur");
            }
            
        }
    }
