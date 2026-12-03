public class Scomparto {
    private String codice;
    private Prodotto prodotto;
    private int quantita;

    public Scomparto(String codice, Prodotto prodotto, int quantita) {
        this.codice = codice;
        this.prodotto = prodotto;
        this.quantita = quantita;
    }

    public String getCodice() {
        return "";
    }

    public Prodotto getProdotto() {
        return null;
    }

    public int getQuantita() {
        return 0;
    }

    public void eroga() {
    }
}