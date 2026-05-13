package org.example;

import javax.swing.*;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexao {

    public static Connection conectar(){
        try{
            return DriverManager.getConnection(
                    "jdcb:myslq://localhost/3306/escola",
                    "root",
                    "mysqlfatec"
            );

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Erro na conexão");
            return null;
        }

    }

}
