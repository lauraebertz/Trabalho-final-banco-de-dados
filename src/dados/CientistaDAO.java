package dados;

import model.Cientista;
import java.sql.*;
import java.util.ArrayList;

public class CientistaDAO {

    // CREATE - Cadastrar cientista
    public void cadastrar(Cientista cientista) throws SQLException {

        String sql = "INSERT INTO trabalho_final.cientistas "
                + "(id_area, nome, biografia) VALUES (?, ?, ?)";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cientista.getIdArea());
            ps.setString(2, cientista.getNome());
            ps.setString(3, cientista.getBiografia());

            ps.executeUpdate();
        }
    }

    // READ - Listar cientistas
    public ArrayList<Cientista> listar() throws SQLException {

        ArrayList<Cientista> cientistas = new ArrayList<>();

        String sql = "SELECT * FROM trabalho_final.cientistas "
                + "ORDER BY id_cientista";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Cientista cientista = new Cientista(
                    rs.getInt("id_cientista"),
                    rs.getInt("id_area"),
                    rs.getString("nome"),
                    rs.getString("biografia")
                );

                cientistas.add(cientista);
            }
        }

        return cientistas;
    }

    // UPDATE - Atualizar cientista
    public boolean atualizar(Cientista cientista) throws SQLException {

        String sql = "UPDATE trabalho_final.cientistas "
                + "SET id_area = ?, nome = ?, biografia = ? "
                + "WHERE id_cientista = ?";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cientista.getIdArea());
            ps.setString(2, cientista.getNome());
            ps.setString(3, cientista.getBiografia());
            ps.setInt(4, cientista.getIdCientista());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE - Excluir cientista
    public boolean excluir(int id) throws SQLException {

        String sql = "DELETE FROM trabalho_final.cientistas "
                + "WHERE id_cientista = ?";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}