package dados;

import model.AreaAtuacao;
import model.TipoContribuicao;
import model.SugestaoCientista;
import java.sql.*;
import java.util.ArrayList;

public class ConsultaDAO {

    public ArrayList<AreaAtuacao> listarAreas()
            throws SQLException {

        ArrayList<AreaAtuacao> areas = new ArrayList<>();

        String sql = "SELECT * FROM trabalho_final.areas_atuacao "
                + "ORDER BY id_area";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                areas.add(new AreaAtuacao(
                    rs.getInt("id_area"),
                    rs.getString("nome_area")
                ));
            }
        }

        return areas;
    }

    public ArrayList<TipoContribuicao> listarTipos()
            throws SQLException {

        ArrayList<TipoContribuicao> tipos = new ArrayList<>();

        String sql = "SELECT * FROM trabalho_final.tipos_contribuicao "
                + "ORDER BY id_tipo";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                tipos.add(new TipoContribuicao(
                    rs.getInt("id_tipo"),
                    rs.getString("nome_tipo")
                ));
            }
        }

        return tipos;
    }

    public ArrayList<SugestaoCientista> listarSugestoes()
            throws SQLException {

        ArrayList<SugestaoCientista> sugestoes = new ArrayList<>();

        String sql = "SELECT * FROM trabalho_final.sugestoes_cientistas "
                + "ORDER BY id_sugestao";

        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                sugestoes.add(new SugestaoCientista(
                    rs.getInt("id_sugestao"),
                    rs.getInt("id_contribuicao"),
                    rs.getInt("id_area"),
                    rs.getString("nome_cientista"),
                    rs.getString("justificativa"),
                    rs.getString("fonte_sugerida")
                ));
            }
        }

        return sugestoes;
    }
}