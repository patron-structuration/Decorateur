public abstract class DecorateurFenetre extends Fenetre {
    private final Fenetre fenetre;

    public DecorateurFenetre(Fenetre fenetre) {
        this.fenetre = fenetre;
    }

    protected Fenetre getFenetre() { return fenetre; }


    @Override
    public void dessiner() {
        fenetre.dessiner();
    }

    @Override
    public void decrire() {
        fenetre.decrire();
    }
}
