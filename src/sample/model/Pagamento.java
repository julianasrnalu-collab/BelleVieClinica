package sample.model;

public class Pagamento {
    private int idPag;
    private String formaPag;
    private int valorTot;
    private int valorSinal;
    private boolean sinalPago;

    public int getIdPag() {
        return idPag;
    }

    public void setIdPag(int idPag) {
        this.idPag = idPag;
    }

    public String getFormaPag() {
        return formaPag;
    }

    public void setFormaPag(String formaPag) {
        this.formaPag = formaPag;
    }

    public int getValorTot() {
        return valorTot;
    }

    public void setValorTot(int valorTot) {
        this.valorTot = valorTot;
    }

    public int getValorSinal() {
        return valorSinal;
    }

    public void setValorSinal(int valorSinal) {
        this.valorSinal = valorSinal;
    }

    public boolean isSinalPago() {
        return sinalPago;
    }

    public void setSinalPago(boolean sinalPago) {
        this.sinalPago = sinalPago;
    }
}
