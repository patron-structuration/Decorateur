public class DecorateurCurseurHorizontal extends DecorateurFenetre {

    public DecorateurCurseurHorizontal(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerCurseurHorizontal();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println(" + avec curseur horizontal");
    }

    private void dessinerCurseurHorizontal() {
        System.out.println("Decorateur curseur horizontal => dessiner curseur horizontal");
    }
}
