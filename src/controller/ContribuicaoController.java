package controller;

import dados.ContribuicaoDAO;
import model.Contribuicao;
import exception.BancoException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.time.LocalDate;

public class ContribuicaoController {

    private ContribuicaoDAO dao = new ContribuicaoDAO();

    public void cadastrar(int idTipo, String comentario)
            throws SQLException {

        if (comentario.trim().isEmpty()) {
            throw new BancoException("Informe um comentario.");
        }

        if (idTipo <= 0) {
            throw new BancoException("Tipo de contribuicao invalido.");
        }

        Contribuicao contribuicao = new Contribuicao(
            0, idTipo, comentario,
            LocalDate.now(), "Pendente"
        );

        dao.cadastrar(contribuicao);
    }

    public ArrayList<Contribuicao> listar()
            throws SQLException {

        return dao.listar();
    }

    public boolean atualizar(int id, int idTipo,
                             String comentario, String status)
                             throws SQLException {

        if (comentario.trim().isEmpty()) {
            throw new BancoException("Informe um comentario.");
        }

        if (idTipo <= 0) {
            throw new BancoException("Tipo de contribuicao invalido.");
        }

        if (status.trim().isEmpty()) {
            throw new BancoException("Informe o status.");
        }

        Contribuicao contribuicao = new Contribuicao(
            id, idTipo, comentario,
            LocalDate.now(), status
        );

        return dao.atualizar(contribuicao);
    }

    public boolean excluir(int id) throws SQLException {
        return dao.excluir(id);
    }
}