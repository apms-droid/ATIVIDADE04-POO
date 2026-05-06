// Nome Completo: Ana Paula Martins dos Santos 
import javax.swing.JOptionPane;
import java.text.DecimalFormat;

public class Atividade04Ex02 {
    public static void main(String[] args) {
        String op = JOptionPane.showInputDialog("Escolha: +, -, *, /, resto, potencia");
        double v1 = Double.parseDouble(JOptionPane.showInputDialog("Valor 1:"));
        double v2 = Double.parseDouble(JOptionPane.showInputDialog("Valor 2:"));
        double res = 0;

        switch (op.toLowerCase()) {
            case "+": res = v1 + v2; break;
            case "-": res = v1 - v2; break;
            case "*": res = v1 * v2; break;
            case "/": res = v1 / v2; break;
            case "resto": res = v1 % v2; break;
            case "potencia": res = Math.pow(v1, v2); break;
            default: JOptionPane.showMessageDialog(null, "Operação Inválida"); return;
        }

        DecimalFormat df = new DecimalFormat("#,##0.00");
        JOptionPane.showMessageDialog(null, "Resultado: " + df.format(res));
    }
}
