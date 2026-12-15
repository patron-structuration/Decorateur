public class DecorateurAgLuminosite extends DecorateurFenetre {

    public DecorateurAgLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        augmenterLuminosite();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println(" + avec luminosite augmentee");
    }

    private void augmenterLuminosite() {
        System.out.println("Decorateur AgLuminosite => augmenter luminosite");
    }
}
