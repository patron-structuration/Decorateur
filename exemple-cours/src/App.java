public class App {
    public static void main(String[] args) throws Exception {
        Fenetre simple = new FenetreSimple();
        System.out.println("=== Fenetre simple ===");
        simple.dessiner();
        simple.decrire();

        Fenetre decoree = new DecorateurAgLuminosite(
                              new DecorateurCurseurHorizontal(
                                  new DecorateurCurseurVertical(
                                      new FenetreSimple())));
        System.out.println();
        System.out.println("=== Fenetre decoree (vertical + horizontal + luminosite+) ===");
        decoree.dessiner();
        System.out.println("---");
        decoree.decrire();

        Fenetre autre = new DecorateurDmLuminosite(new DecorateurCurseurVertical(new FenetreSimple()));
        System.out.println();
        System.out.println("=== Autre combinaison (vertical + luminosite-) ===");
        autre.dessiner();
        System.out.println("---");
        autre.decrire();
    }
}
