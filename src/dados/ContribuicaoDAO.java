package dados;

import model.Contribuicao;
import java.sql.*;
import java.util.ArrayList;

public class ContribuicaoDAO {

    // CREATE - Cadastrar contribuicao
    public void cadastrar(Contribuicao contribuicao)
            throws SQLException {

        String sql = "INSERT INTO trabalho_final.contribuicoes "
                + "(id_tipo, comentario) VALUES (?, ?)";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, contribuicao.getIdTipo());
            ps.setString(2, contribuicao.getComentario());

            ps.executeUpdate();
        }
    }

    // READ - Listar contribuicoes
    public ArrayList<Contribuicao> listar() throws SQLException {

        ArrayList<Contribuicao> contribuicoes = new ArrayList<>();

        String sql = "SELECT * FROM trabalho_final.contribuicoes "
                + "ORDER BY id_contribuicao";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Contribuicao contribuicao = new Contribuicao(
                    rs.getInt("id_contribuicao"),
                    rs.getInt("id_tipo"),
                    rs.getString("comentario"),
                    rs.getDate("data_envio").toLocalDate(),
                    rs.getString("status")
                );

                contribuicoes.add(contribuicao);
            }
        }

        return contribuicoes;
    }

    // UPDATE - Atualizar contribuicao
    public boolean atualizar(Contribuicao contribuicao)
            throws SQLException {

        String sql = "UPDATE trabalho_final.contribuicoes "
                + "SET id_tipo = ?, comentario = ?, status = ? "
                + "WHERE id_contribuicao = ?";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, contribuicao.getIdTipo());
            ps.setString(2, contribuicao.getComentario());
            ps.setString(3, contribuicao.getStatus());
            ps.setInt(4, contribuicao.getIdContribuicao());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE - Excluir contribuicao
    public boolean excluir(int id) throws SQLException {

        String sql = "DELETE FROM trabalho_final.contribuicoes "
                + "WHERE id_contribuicao = ?";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}