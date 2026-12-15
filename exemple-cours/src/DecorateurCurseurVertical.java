public class DecorateurCurseurVertical extends DecorateurFenetre {

    public DecorateurCurseurVertical(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerCurseurVertical();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println(" + avec curseur vertical");
    }

    private void dessinerCurseurVertical() {
        System.out.println("Decorateur curseur vertical => dessiner curseur vertical");
    }
}
