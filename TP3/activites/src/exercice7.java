public class exercice7 {
public static void main (string []arges){
    Scanner sc=new Scanner(System.in);
    System.Out.println("ecrire un nombre entier sous forme d'un chaine");
    String chaine=sc.nextline();
    try{
        int nombre=Integre.valueOf(chaine);
        System.Out.println("Conversion réussie:"+nombre);
    }catch(Exception e){
        System.Out.println("Erreir:la chaine n'est pas un entier valide.");
    }
    sc.close();
}
}
