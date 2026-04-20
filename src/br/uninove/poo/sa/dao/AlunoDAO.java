package br.uninove.poo.sa.dao;

import br.uninove.poo.sa.negocio.Aluno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AlunoDAO {
    public void cadastrar(Aluno aluno) throws SQLException {
    String sql = "INSERT INTO tb_aluno (ra, nome, curso, nota_vestibular, " +
                 "cep, logradouro, numero, bairro, cidade, estado, pais, complemento) " +
                 "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    
    try (Connection conn = FabricaConexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        // Dados do Aluno
        stmt.setLong(1, aluno.getRegistroAcademico());
        stmt.setString(2, aluno.getNome());
        stmt.setString(3, aluno.getCurso());
        stmt.setFloat(4, aluno.getNotaVestibular());
        
        // Dados do Endereço
        stmt.setLong(5, aluno.getEndereco().getCep());
        stmt.setString(6, aluno.getEndereco().getLogradouro());
        stmt.setInt(7, aluno.getEndereco().getNumero());
        stmt.setString(8, aluno.getEndereco().getBairro());
        stmt.setString(9, aluno.getEndereco().getCidade());
        stmt.setString(10, aluno.getEndereco().getEstado());
        stmt.setString(11, aluno.getEndereco().getPais());
        stmt.setString(12, aluno.getEndereco().getComplemento());
        
        stmt.executeUpdate();
    }
}
}
