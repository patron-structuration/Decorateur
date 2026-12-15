public class DecorateurBordure extends DecorateurFenetre {

    public DecorateurBordure(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerBordure();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println(" + avec bordure");
    }

    private void dessinerBordure() {
        System.out.println("Decorateur bordure => dessiner bordure");
    }
}
