public class DebugTPFinal {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez une phrase : ");
        String phrase = sc.nextLine();
        String[] mots = phrase.split(" ");
        int nbMots = mots.length;
        int nbVoyelles = 0;
        String motLePlusLong = "";  
        int max = 9999; 
        for (String m : mots) {
            for (char c : m.toLowerCase().toCharArray()) {
                if ("aeiouy".indexOf(c) != -1) {
                    nbVoyelles++;
                }
            }
              if (m.length() > max) {
                motLePlusLong = m;
                max = m.length();
            }
        }
        System.out.println("Nombre de mots : " + nbMots);
        System.out.println("Nombre de voyelles : " + nbVoyelles);
        System.out.println("Mot le plus long : " + motLePlusLong);
        sc.close();
    }
}
