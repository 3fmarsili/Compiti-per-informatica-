public class Distributore {
    private Scomparto[] scomparti;
    private Gettoniera gettoniera;
    private int numScomparti;

    public Distributore(int capacita) {
        this.scomparti = new Scomparto[capacita];
        this.gettoniera = new Gettoniera();
        this.numScomparti = 0;
    }

    public void aggiungiScomparto(Scomparto s) {
    }

    public void inserisciMoneta(double importo) {
    }

    public boolean selezionaProdotto(String codice) {
        return false;
    }

    public double richiediResto() {
        return 0.0;
    }
}