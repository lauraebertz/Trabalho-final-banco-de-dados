package model;

public class Cientista {
    private int idCientista;
    private int idArea;
    private String nome;
    private String biografia;

    public Cientista(int idCientista, int idArea,
                     String nome, String biografia) {
        this.idCientista = idCientista;
        this.idArea = idArea;
        this.nome = nome;
        this.biografia = biografia;
    }
    public int getIdCientista() { return idCientista; }
    public int getIdArea() { return idArea; }
    public String getNome() { return nome; }
    public String getBiografia() { return biografia; }
    public void setIdArea(int idArea) { this.idArea = idArea; }
    public void setNome(String nome) { this.nome = nome; }
    public void setBiografia(String biografia) { this.biografia = biografia; }

    @Override
    public String toString() {
        return idCientista + " - " + nome + " | Area: " + idArea
                + " | Biografia: " + biografia;
    }
}
