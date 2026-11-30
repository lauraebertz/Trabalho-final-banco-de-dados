package controller;

import dados.CientistaDAO;
import model.Cientista;
import exception.BancoException;
import java.sql.SQLException;
import java.util.ArrayList;

public class CientistaController {

    private CientistaDAO dao = new CientistaDAO();

    public void cadastrar(int idArea, String nome,
                         String biografia) throws SQLException {

        if (nome.trim().isEmpty()) {
            throw new BancoException("Informe o nome da cientista.");
        }

        if (idArea <= 0) {
            throw new BancoException("Area de atuacao invalida.");
        }

        Cientista cientista = new Cientista(
            0, idArea, nome, biografia
        );

        dao.cadastrar(cientista);
    }

    public ArrayList<Cientista> listar() throws SQLException {
        return dao.listar();
    }

    public boolean atualizar(int id, int idArea,
                             String nome, String biografia)
                             throws SQLException {

        if (nome.trim().isEmpty()) {
            throw new BancoException("Informe o nome da cientista.");
        }

        if (idArea <= 0) {
            throw new BancoException("Area de atuacao invalida.");
        }

        Cientista cientista = new Cientista(
            id, idArea, nome, biografia
        );

        return dao.atualizar(cientista);
    }

    public boolean excluir(int id) throws SQLException {
        return dao.excluir(id);
    }
}