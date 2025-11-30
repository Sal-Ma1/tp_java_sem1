public class exercice5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Entrez un texte (max 50 caractères) :");
        String texte = sc.nextLine();

        if (texte.length() > 50) {
            System.out.println("Erreur : le texte dépasse 50 caractères.");
            return;
        }

        int compteur = 0;

        for (int i = 0; i < texte.length(); i++) {
            char c = texte.charAt(i);
            if (c >= 'a' && c <= 'z') {
                compteur++;
            }
        }

        System.out.println("Nombre de lettres minuscules : " + compteur);
        sc.close();
    }
}
 
