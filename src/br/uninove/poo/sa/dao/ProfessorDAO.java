package br.uninove.poo.sa.dao;

import br.uninove.poo.sa.negocio.Professor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProfessorDAO {
    public void cadastrar(Professor prof) throws SQLException {
    // Conte comigo: 12 colunas
    String sql = "INSERT INTO tb_professor (matricula, nome, salario, dt_contratacao, " +
                 "cep, logradouro, numero, bairro, cidade, estado, pais, complemento) " +
                 "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"; // PRECISA DE EXATAMENTE 12 INTERROGAÇÕES
    
    try (Connection conn = FabricaConexao.getConexao();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setLong(1, prof.getMatricula());
        stmt.setString(2, prof.getNome());
        stmt.setDouble(3, prof.getSalario());
        stmt.setString(4, prof.getDtContratacao());
        
        // Dados do Endereço
        stmt.setLong(5, prof.getEndereco().getCep());
        stmt.setString(6, prof.getEndereco().getLogradouro());
        stmt.setInt(7, prof.getEndereco().getNumero());
        stmt.setString(8, prof.getEndereco().getBairro());
        stmt.setString(9, prof.getEndereco().getCidade());
        stmt.setString(10, prof.getEndereco().getEstado());
        stmt.setString(11, prof.getEndereco().getPais());
        stmt.setString(12, prof.getEndereco().getComplemento());
        
        int rows = stmt.executeUpdate();
        System.out.println(">>> Sucesso! Linhas afetadas: " + rows);
    }
}
}