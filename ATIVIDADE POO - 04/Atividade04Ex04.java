// Nome Completo: Ana Paula Martins dos Santos 

import javax.swing.JOptionPane;

public class Atividade04Ex04 {
    public static void main(String[] args) {
        String nome = "Sistema Inteligente";

        // Pergunta 1: Comida
        String r1 = JOptionPane.showInputDialog("Qual seu prato preferido?").toLowerCase();
        if (r1.contains("lasanha") || r1.contains("pizza") || r1.contains("churrasco")) {
            JOptionPane.showMessageDialog(null, "Eu adoro esses pratos!", nome, 1);
        } else {
            JOptionPane.showMessageDialog(null, "Disso eu não gosto muito!", nome, 1);
        }

        // Pergunta 2: Hobby
        String r2 = JOptionPane.showInputDialog("O que você gosta de fazer no tempo livre?").toLowerCase();
        if (r2.contains("ler") || r2.contains("estudar") || r2.contains("programar")) {
            JOptionPane.showMessageDialog(null, "Que hábito produtivo incrível!", nome, 1);
        } else {
            JOptionPane.showMessageDialog(null, "Parece divertido, mas prefiro ler!", nome, 1);
        }

        // Pergunta 3: Clima
        String r3 = JOptionPane.showInputDialog("Qual seu clima favorito?").toLowerCase();
        if (r3.contains("frio") || r3.contains("inverno") || r3.contains("neve")) {
            JOptionPane.showMessageDialog(null, "O frio é elegante, concordo!", nome, 1);
        } else {
            JOptionPane.showMessageDialog(null, "Eu prefiro o frio!", nome, 1);
        }
    }
}
