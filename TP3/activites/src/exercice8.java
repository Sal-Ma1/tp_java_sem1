public class exercice8 {
public static void main(String[]arges){
    Scanner sc= new Scanner(System.in);
    System.Out.println("donnée un phrase:");
    String phrase=sc.nextline();
    String[]mots= phrase.trim().split("\\s+");
    System.Out.println("nombre de mots:"+mots.length);
    for (String mot:mots){
        System.Out.println(mot+"("+mot.length()+"lettres)");
    }
    sc.close();
}
}
