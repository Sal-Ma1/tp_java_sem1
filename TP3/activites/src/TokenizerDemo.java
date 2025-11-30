public class TokenizerDemo {
 piblic static void main (sting[]args){
    String texte1 ="bonjour les etudients, bienvenue en java";
    StringTokenizer st1= new StringTokenizer("texte1");
    System.Out.println("Decoupage du texte en mots:");
    while(st1.hasMoreToken()){
        System.Out.println(st1.nextToken());
    }
System.Out.println("le texte principale est:"+texte1);
 }
}
