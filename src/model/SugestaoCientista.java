package model;

public class SugestaoCientista {

    private int idSugestao;
    private int idContribuicao;
    private int idArea;
    private String nomeCientista;
    private String justificativa;
    private String fonteSugerida;

    public SugestaoCientista(int idSugestao,
                            int idContribuicao,
                            int idArea,
                            String nomeCientista,
                            String justificativa,
                            String fonteSugerida) {

        this.idSugestao = idSugestao;
        this.idContribuicao = idContribuicao;
        this.idArea = idArea;
        this.nomeCientista = nomeCientista;
        this.justificativa = justificativa;
        this.fonteSugerida = fonteSugerida;
    }

    public int getIdSugestao() {
        return idSugestao;
    }

    public int getIdContribuicao() {
        return idContribuicao;
    }

    public int getIdArea() {
        return idArea;
    }

    public String getNomeCientista() {
        return nomeCientista;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public String getFonteSugerida() {
        return fonteSugerida;
    }

    public void setIdArea(int idArea) {
        this.idArea = idArea;
    }

    public void setNomeCientista(String nomeCientista) {
        this.nomeCientista = nomeCientista;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }

    public void setFonteSugerida(String fonteSugerida) {
        this.fonteSugerida = fonteSugerida;
    }

    @Override
    public String toString() {
        return idSugestao + " - " + nomeCientista
                + " | Justificativa: " + justificativa
                + " | Fonte: " + fonteSugerida;
    }
}