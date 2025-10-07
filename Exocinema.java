public class Exocinema {
    public static void main(String[] args) {
        int âge = 12;
        boolean accompagné = true;
        boolean interdit = false;
        boolean autorisée = !interdit && (âge >= 14 || accompagné);

        if (autorisée) {
            System.out.println("Entrée autorisée");
        } else {
            System.out.println("Entrée refusée");
        }
    }
}