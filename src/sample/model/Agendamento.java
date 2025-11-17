package sample.model;

public class Agendamento {
    private int idAg;
    private String dtAg;
    private String horaAg;
    private String statusAg;

    public int getIdAg() {
        return idAg;
    }

    public void setIdAg(int idAg) {
        this.idAg = idAg;
    }

    public String getDtAg() {
        return dtAg;
    }

    public void setDtAg(String dtAg) {
        this.dtAg = dtAg;
    }

    public String getHoraAg() {
        return horaAg;
    }

    public void setHoraAg(String horaAg) {
        this.horaAg = horaAg;
    }

    public String getStatusAg() {
        return statusAg;
    }

    public void setStatusAg(String statusAg) {
        this.statusAg = statusAg;
    }
}
