
public class Exercice4 {
 public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                int base = 'a';
                char shifted = (char) ( ( (c - base) + shift ) % 26 + base );
                sb.append(shifted);
            } else if (c >= 'A' && c <= 'Z') {
                int base = 'A';
                char shifted = (char) ( ( (c - base) + shift ) % 26 + base );
                sb.append(shifted);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Entrez une chaîne (max 30 caractères) :");
        String line = sc.nextLine();

        if (line.length() > 30) {
            System.out.println("Erreur : la chaîne dépasse 30 caractères.");
            sc.close();
            return;
        }

        String result = caesarShift(line, 3);
        System.out.println("Chaîne codée : " + result);
        sc.close();
    }
}
