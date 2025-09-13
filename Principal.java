package view;

import controller.FatController;
import javax.swing.JOptionPane;

public class Principal {

	public static void main(String[] args) {
		int n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número entre 0 e 10: "));
		while (n < 0 || n > 10) {
			JOptionPane.showMessageDialog(null, "Este valor não é válido!");
			n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número entre 0 e 10: "));
		}
		FatController f = new FatController();
		JOptionPane.showMessageDialog(null, "O fatorial de " +n+ " é igual a " +f.Fatorial(n));

	}

}
