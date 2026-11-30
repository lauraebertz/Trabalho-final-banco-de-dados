package model;

public class TipoContribuicao {

    private int idTipo;
    private String nomeTipo;

    public TipoContribuicao(int idTipo, String nomeTipo) {
        this.idTipo = idTipo;
        this.nomeTipo = nomeTipo;
    }

    public int getIdTipo() {
        return idTipo;
    }

    public String getNomeTipo() {
        return nomeTipo;
    }

    public void setNomeTipo(String nomeTipo) {
        this.nomeTipo = nomeTipo;
    }

    @Override
    public String toString() {
        return idTipo + " - " + nomeTipo;
    }
}