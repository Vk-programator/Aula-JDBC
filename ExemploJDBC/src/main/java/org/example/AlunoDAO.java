package org.example;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AlunoDAO {
    public void cadastrar(Aluno aluno){
        Connection conn = Conexao.conectar();

        String sql = "INSERT INTO aluno (nome, idade)"+
                " values (?,?)";

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getIdade());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Aluno inserido com sucesso!");
            stmt.close();
            conn.close();

        }catch (SQLException e){
            JOptionPane.showMessageDialog(null,"Erro ao cadastrar aluno\n"
            + e.getMessage());

        }
    }

    public void listar(String nome){
        Connection conn = Conexao.conectar();

        String sql = "SELECT * FROM aluno WHERE nome = ?";

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nome);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()){
                String resultado =
                        "Nome: "+ rs.getString("nome")+
                        "\nIdade: " + rs.getInt("idade");
                JOptionPane.showMessageDialog(null, resultado);
            }else {
                JOptionPane.showMessageDialog(null,"Aluno não encontrado");
            }

            stmt.close();
            conn.close();


        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Erro ao consutar tabela: " + e.getMessage());
        }
    }

}
