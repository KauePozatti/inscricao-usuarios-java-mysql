package dao;

import conexao.Conexao;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UsuarioDAO {
    public void salvar(Usuario u) {
        String sql = "INSERT INTO usuario (nome_completo, email, telefone, idade, genero, cidade, estado, curso_interesse) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, u.getNomeCompleto());
            stmt.setString(2, u.getEmail());
            stmt.setString(3, u.getTelefone());
            stmt.setInt(4, u.getIdade());
            stmt.setString(5, u.getGenero());
            stmt.setString(6, u.getCidade());
            stmt.setString(7, u.getEstado());
            stmt.setString(8, u.getCursoInteresse());

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
