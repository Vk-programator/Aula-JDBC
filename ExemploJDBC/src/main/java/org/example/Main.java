package org.example;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        AlunoDAO alunoDAO = new AlunoDAO();
        
        String nome = JOptionPane.showInputDialog("Digite o nome:");
        int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite a idade:"));

        alunoDAO.cadastrar(new Aluno(nome, idade));


        String busca = JOptionPane.showInputDialog("Procurar por nome");
        alunoDAO.listar("Victor");

    }
}