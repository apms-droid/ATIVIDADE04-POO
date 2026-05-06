
//Nome Completo: Ana Paula Martins dos Santos

import javax.swing.JOptionPane;

public class Atividade04Ex01 {
    public static void main(String[] args) {
        int inicio = Integer.parseInt(JOptionPane.showInputDialog("Valor inicial:"));
        int fim = Integer.parseInt(JOptionPane.showInputDialog("Valor final:"));
        
        String resultado = "Contagem: ";
        for (int i = inicio; i <= fim; i++) {
            resultado += i + " ";
        }
        
        JOptionPane.showMessageDialog(null, resultado);
    }
}
