public class DecorateurDmLuminosite extends DecorateurFenetre {

    public DecorateurDmLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        diminuerLuminosite();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println(" + avec luminosite diminuee");
    }

    private void diminuerLuminosite() {
        System.out.println("Decorateur DmLuminosite => diminuer luminosite");
    }
}
