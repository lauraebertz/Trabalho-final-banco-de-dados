package model;

import java.time.LocalDate;

public class Contribuicao {
     private int idContribuicao;
    private int idTipo;
    private String comentario;
    private LocalDate dataEnvio;
    private String status;

    public Contribuicao(int idContribuicao, int idTipo,
                        String comentario,
                        LocalDate dataEnvio, String status) {

        this.idContribuicao = idContribuicao;
        this.idTipo = idTipo;
        this.comentario = comentario;
        this.dataEnvio = dataEnvio;
        this.status = status;
    }

    public int getIdContribuicao() {
        return idContribuicao;
    }

    public int getIdTipo() {
        return idTipo;
    }

    public String getComentario() {
        return comentario;
    }

    public LocalDate getDataEnvio() {
        return dataEnvio;
    }

    public String getStatus() {
        return status;
    }

    public void setIdTipo(int idTipo) {
        this.idTipo = idTipo;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return idContribuicao + " - " + comentario
                + " | Data: " + dataEnvio
                + " | Status: " + status;
    }
}
