package br.uninove.poo.sa.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FabricaConexao {
    // Verifique se a sua senha do MySQL no Workbench é vazia "" ou se você definiu uma
    private static final String URL = "jdbc:mysql://localhost:3306/uninove_db";
    private static final String USUARIO = "root";
    private static final String SENHA = "lcqs123"; 

    public static Connection getConexao() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver não encontrado!", e);
        }
    }
}
