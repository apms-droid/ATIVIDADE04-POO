//Nome Completo: Ana Paula Martins dos Santos 

import javax.swing.JOptionPane;

public class Atividade04Ex03 {
    public static void main(String[] args) {
        String texto = JOptionPane.showInputDialog("Digite um texto:");
        
        // O modificador (?i) ignora maiúsculas/minúsculas
        String semVogais = texto.replaceAll("(?i)[aeiouáéíóúàèìòùâêîôûãõ]", "");
        
        JOptionPane.showMessageDialog(null, "Resultado: " + semVogais);
    }
}