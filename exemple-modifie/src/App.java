public class App {
    public static void main(String[] args) throws Exception {
        Fenetre simple = new FenetreSimple();
        System.out.println("=== Fenetre simple ===");
        simple.dessiner();
        simple.decrire();

        Fenetre avecBordure = new DecorateurBordure(new FenetreSimple());
        System.out.println();
        System.out.println("=== Fenetre avec bordure ===");
        avecBordure.dessiner();
        System.out.println("---");
        avecBordure.decrire();

        Fenetre complete = new DecorateurBordure(
                               new DecorateurAgLuminosite(
                                   new DecorateurCurseurHorizontal(
                                       new DecorateurCurseurVertical(
                                           new FenetreSimple()))));
        System.out.println();
        System.out.println("=== Fenetre complete (vertical + horizontal + luminosite+ + bordure) ===");
        complete.dessiner();
        System.out.println("---");
        complete.decrire();

        Fenetre autre = new DecorateurDmLuminosite(new DecorateurBordure(new FenetreSimple()));
        System.out.println();
        System.out.println("=== Autre combinaison (bordure + luminosite-) ===");
        autre.dessiner();
        System.out.println("---");
        autre.decrire();
    }
}
