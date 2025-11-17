package sample.model;

public class Estoque {
    private int idMovEst;
    private String tipoMov;
    private int quant;
    private String dtMov;

    public int getIdMovEst() {
        return idMovEst;
    }

    public void setIdMovEst(int idMovEst) {
        this.idMovEst = idMovEst;
    }

    public String getTipoMov() {
        return tipoMov;
    }

    public void setTipoMov(String tipoMov) {
        this.tipoMov = tipoMov;
    }

    public int getQuant() {
        return quant;
    }

    public void setQuant(int quant) {
        this.quant = quant;
    }

    public String getDtMov() {
        return dtMov;
    }

    public void setDtMov(String dtMov) {
        this.dtMov = dtMov;
    }

}
