package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Filme;
import util.ConnectionFactory;

public class FilmeDao {

    // TODO SALVAR
    public void salvar(Filme filme) throws Exception {

        String sql = "INSERT INTO filme (nome, diretor, genero, disponivel) VALUES (?, ?, ?, ?)";

        try (Connection c = ConnectionFactory.getConnection();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, filme.getNome());
            ps.setString(2, filme.getDiretor());
            ps.setString(3, filme.getGenero());
            ps.setBoolean(4, filme.getDisponivel());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                filme.setId(rs.getInt(1));
            }
        }
    }

    // TODO LISTAR
    public List<Filme> listar() throws Exception {

        List<Filme> filmes = new ArrayList<>();
        String sql = "SELECT * FROM filme";

        try (Connection c = ConnectionFactory.getConnection();
                Statement st = c.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                filmes.add(new Filme(rs.getInt("id"), rs.getString("nome"), rs.getString("diretor"),
                        rs.getString("genero"), rs.getBoolean("disponivel")));
            }
        }
        return filmes;
    }

    // TODO REMOVER
    public void remover(int id) throws Exception {
        String sql = "DELETE FROM filme WHERE id=?";
        try (Connection c = ConnectionFactory.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // TODO BUSCAR
    public Filme buscar(int id) throws Exception {
        String sql = "SELECT * FROM filme WHERE id = ?";

        try (Connection c = ConnectionFactory.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Filme(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("diretor"),
                        rs.getString("genero"),
                        rs.getBoolean("disponivel"));
            }
        }

        return null;
    }

    // TODO ATUALIZAR
    public void atualizar(Filme filme) throws Exception {
        String sql = "UPDATE filme SET nome = ?, diretor = ?, genero = ?, disponivel = ? WHERE id = ?";

        try (Connection c = ConnectionFactory.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {

                    ps.setString(1, filme.getNome());
                    ps.setString(2, filme.getDiretor());
                    ps.setString(3, filme.getGenero());
                    ps.setBoolean(4, filme.getDisponivel());
                    ps.setInt(5, filme.getId());

                    ps.execute();
        }
    }

}