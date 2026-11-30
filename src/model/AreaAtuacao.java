package model;

public class AreaAtuacao {
    private int idArea;
    private String nomeArea;

    public AreaAtuacao(int idArea, String nomeArea) {
        this.idArea = idArea;
        this.nomeArea = nomeArea;
    }

    public int getIdArea() {
        return idArea;
    }

    public String getNomeArea() {
        return nomeArea;
    }

    public void setNomeArea(String nomeArea) {
        this.nomeArea = nomeArea;
    }

    @Override
    public String toString() {
        return idArea + " - " + nomeArea;
    }
}
