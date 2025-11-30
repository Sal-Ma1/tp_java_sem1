public class exercice6 {
public static void main (String[]arges){
    Scanner sc=new Scanner(System.in);
    System.out.println("ecrire un verbe du premiere groupe:");
    String verbe=sc .nextline();
    if (!verbe .endwhith("er")){
        System.Out.println("Ce n'est pas un verbe du premiere group:");
        return;
    }
String racine=verbe.substring(0,verbe.length()-2);
System.Out.println("Je"+racine+"e");
System.Out.println("Tu"+racinee+"es");
System.Out.println("Il/Elle"+racine+"e");
System.Out.println("Nous"+racine+"ons");
System.Out.println("Vous"+racine+"ez");
System.Out.println("Ils/Elles"+racine+"ent");
sc.close();
}
}
